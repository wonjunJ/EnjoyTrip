package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.UserLoginRequest;
import com.ssafy.enjoytrip.service.UserService;
import com.ssafy.enjoytrip.utils.JWTUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@Slf4j
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Api(value = "SSAFY" , tags = {"USER"})
public class UserController {

    private final UserService userService;
    private final JWTUtil jwtUtil;

    private int cookieAge = 60 * 60 * 24 * 365 * 40;

    @ApiOperation(value = "아이디 중복체크")
    @GetMapping("/{userid}")
    public void idCheck(@PathVariable("userid") String userId) {
        log.info("idCheck 진입");
        userService.idCheck(userId);
    }

    @ApiOperation(value = "회원가입", response = String.class)
    @PostMapping("/join")
    public String join(@RequestBody User user) {
        log.debug(user.getUser_name());
        userService.joinMember(user);
        return "success";
    }

    //아이디 저장여부는 saveid에 담기(저장일 경우 "ok")
    //아이디는 키값 userid에 비밀번호는 키값 userpwd에 담아서 보내기
    @ApiOperation(value = "로그인", response = String.class)
    @PostMapping("/login")
    public String login(@RequestBody UserLoginRequest loginRequest, HttpServletResponse response) {
        User user = userService.checkMember(loginRequest.getUserId(), loginRequest.getUserPassword());
        String token = jwtUtil.createAndGetToken(user.getUser_id());

        setCookie(loginRequest, response);
        return token;
    }

    @ApiOperation(value = "로그아웃")
    @GetMapping("/logout")
    public void logout(Authentication authentication) {
        String userId = authentication.getName();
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
