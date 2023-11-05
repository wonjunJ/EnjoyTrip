package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.service.UserService;
import com.ssafy.enjoytrip.utils.JWTUtil;
import groovy.util.logging.Slf4j;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {
    private UserService userService;
    private RedisTemplate<Object, Object> redisTemplate;
    @Autowired
    public UserController(UserService userService){
        this.userService = userService;
    }

    @Value("${jwt.token.secret}")
    private String key;
    private Long expireTimeMs = 1000 * 60 * 60l; //1시간 설정
    @GetMapping("/{userid}")
    public ResponseEntity<?> idCheck(@PathVariable("userid") String userId) {
        try {
            System.out.println("here?????");
            int cnt = userService.idCheck(userId);
            System.out.println(cnt);
            if(cnt == 0){
                return ResponseEntity
                        .status(HttpStatus.OK)
                        .body(cnt);
            }else{
                return ResponseEntity
                        .status(HttpStatus.IM_USED)
                        .body(cnt);
            }
        }catch (Exception e){
            return exceptionHandling(e);
        }
    }

    @PostMapping("/join")
    public ResponseEntity<?> join(@RequestBody User user) {
        try{
            System.out.println(user.getUser_name());
            userService.joinMember(user);
            return new ResponseEntity<String>("success", HttpStatus.OK);
        }catch (Exception e){
            return exceptionHandling(e);
        }
//        try {
//            memberService.joinMember(memberDto);
//            return "redirect:/user/login";
//        } catch (Exception e) {
//            e.printStackTrace();
//            model.addAttribute("msg", "회원 가입 중 문제 발생!!!");
//            return "error/error";
//        }
    }

    //아이디 저장여부는 saveid에 담기(저장일 경우 "ok")
    //아이디는 키값 userid에 비밀번호는 키값 userpwd에 담아서 보내기
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> map, HttpSession session, HttpServletResponse response) {
        //System.out.println("login gogogogo");
//        logger.debug("login map : {}", map);
        try {
            User user = userService.loginMember(map);
            if(user != null) {
                //session.setAttribute("userinfo", user);
                String token = JWTUtil.createToken(user.getUser_id(), key, expireTimeMs);

                redisTemplate.opsForValue().set("RT:" + user.getUser_id(), token, Duration.parse(JWTUtil.getExpiration(token, key)));
                Cookie cookie = new Cookie("ssafy_id", map.get("userid"));
                cookie.setPath("/board");
                if(map.get("saveid") != null && "ok".equals(map.get("saveid"))) {
                    cookie.setMaxAge(60*60*24*365*40);
                } else {
                    cookie.setMaxAge(0);
                }
                response.addCookie(cookie);
                Map<String, String> json = new HashMap<>();
                json.put("msg", "success");
                return ResponseEntity
                        .status(HttpStatus.OK)
                        .body(token);
            } else {
                Map<String, String> json = new HashMap<>();
                json.put("msg", "아이디 또는 비밀번호 확인 후 다시 로그인하세요!");
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body(json);
            }
        } catch (Exception e) {
            return exceptionHandling(e);
        }
    }

    @GetMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session) {
        session.invalidate();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(redisTemplate.opsForValue().get("RT:"+authentication.getName()) != null){
            redisTemplate.delete("RT:"+authentication.getName());
        }
        //redisTemplate.opsForValue().set(authentication.getPrincipal(),"logout",);
        return new ResponseEntity<Void>(HttpStatus.OK);
    }

    private ResponseEntity<String> exceptionHandling(Exception e) {
        e.printStackTrace();
        return new ResponseEntity<String>("Error : " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
