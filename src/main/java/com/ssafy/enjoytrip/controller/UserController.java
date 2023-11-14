package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.request.UserLoginRequest;
import com.ssafy.enjoytrip.service.MailService;
import com.ssafy.enjoytrip.service.UserService;
import com.ssafy.enjoytrip.utils.JWTUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Api(value = "SSAFY" , tags = {"USER"})
public class UserController {

    private final UserService userService;
    private final JWTUtil jwtUtil;
    private final MailService mailService;

    private int cookieAge = 60 * 60 * 24 * 365 * 40;

    @ApiOperation(value = "회원정보 반환", response = Map.class)
    @GetMapping("/")
    public Map<String, String> getUserInfo(@AuthenticationPrincipal User token) {
        log.info("회원정보 반환 진입");
        String userId = token.getUser_id();
        User info = userService.getUserInfo(userId);
        Map<String, String> json = new HashMap<>();
        json.put("user_id", info.getUser_id());
        json.put("user_name", info.getUser_name());
        json.put("email_id", info.getEmail_id());
        json.put("email_domain", info.getEmail_domain());
        return json;
    }

    @ApiOperation(value = "아이디 중복체크")
    @GetMapping("/{userid}")
    public void idCheck(@PathVariable("userid") String userId) {
        log.info("idCheck 진입");
        userService.idCheck(userId);
    }

    @ApiOperation(value = "회원가입", response = String.class)
    @PostMapping("/join")
    public String join(@RequestBody User user) {
        try {
            log.debug(user.getUser_name());
            userService.joinMember(user);
            return "success";
        }catch (DuplicateKeyException e){
            e.printStackTrace();
            return "failed";
        }
    }

    //아이디 저장여부는 saveId에 담기(저장일 경우 "ok")
    //아이디는 키값 userId에 비밀번호는 키값 userPassword에 담아서 보내기
    @ApiOperation(value = "로그인", response = String.class)
    @PostMapping("/login")
    public String login(@RequestBody UserLoginRequest loginRequest, HttpServletResponse response) {
        User user = userService.checkMember(loginRequest.getUserId(), loginRequest.getUserPassword());
        String token = jwtUtil.createAndGetToken(user.getUser_id());

        setCookie(loginRequest, response);
        return token;
    }

    @ApiOperation(value = "회원정보 수정", response = String.class)
    @PutMapping("/modify")
    public String modifyUserInfo(@RequestBody User user, @AuthenticationPrincipal User token) {
        if(user.getUser_id().equals(token.getUser_id())){
            userService.modifyUserInfo(user);
            return "회원정보 수정 완료";
        }else{
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }

    @ApiOperation(value = "회원 탈퇴", response = String.class)
    @DeleteMapping("/delete")
    public String deleteUser(@RequestBody User user, @AuthenticationPrincipal User token) {
        if(user.getUser_id() != null && user.getUser_id().equals(token.getUser_id())){
            userService.deleteUser(user.getUser_id());
            return "회원탈퇴 완료";
        }else{
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }

    @ApiOperation(value = "메일보내기", response = String.class)
    @PostMapping("/send")
    public String sendMail(@RequestBody User user) throws Exception {
        userService.checkUserName(user);
        StringBuilder sb = new StringBuilder();
        sb.append(user.getEmail_id());
        sb.append("@");
        sb.append(user.getEmail_domain());
        mailService.sendCertificationMail(sb.toString());
        return "인증번호 전송 완료";
    }

    @ApiOperation(value = "인증 번호를 활용한 아이디 찾기", response = User.class)
    @PostMapping("/find")
    public Map<String, String> findUserId(@RequestBody User user) {
        User tmp = userService.findUserId(user);
        System.out.println(tmp.getUser_id());
        Map<String, String> json = new HashMap<>();
        json.put("userid", tmp.getUser_id());
        return json;
    }

    @ApiOperation(value = "로그아웃")
    @GetMapping("/logout")
    public void logout(@AuthenticationPrincipal User user) {
        String userId = user.getUser_id();
        jwtUtil.doLogout(userId);
        //Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        if(redisTemplate.opsForValue().get("RT:"+authentication.getName()) != null){
//            redisTemplate.delete("RT:"+authentication.getName());
//        }
        //redisTemplate.opsForValue().set(authentication.getPrincipal(),"logout",);
    }

    private void setCookie(UserLoginRequest loginRequest, HttpServletResponse response){
        Cookie cookie = new Cookie("ssafy_id", loginRequest.getUserId());
        cookie.setPath("/board");

        if("ok".equals(loginRequest.getSaveId())) {
            cookie.setMaxAge(cookieAge);
        } else {
            cookie.setMaxAge(0);
        }

        response.addCookie(cookie);
    }
}
