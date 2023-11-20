package com.ssafy.enjoytrip.config.security;

import com.ssafy.enjoytrip.exception.user.InvalidTokenException;
import com.ssafy.enjoytrip.service.UserService;
import com.ssafy.enjoytrip.utils.JWTUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.server.ResponseStatusException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

//    @Value("${jwt.token.secret}")
//    private String key;

    private final JWTUtil jwtUtil;
    private final RedisTemplate<Object, Object> redisTemplate;
    private final UserService userService;

    //먼저 여기로 요청이 들어온 후에 SecurityConfig에 있는 권한 정보를 확인하러 간다.
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        final String authorization = request.getHeader(HttpHeaders.AUTHORIZATION);
        //System.out.println(authorization);

        if(authorization == null || !authorization.startsWith("Bearer ")){
//            filterChain.doFilter(request, response);
//            return;
            throw new InvalidTokenException("유효한 토큰이 아닙니다.");
        }
        String token = authorization.split(" ")[1];
        //System.out.println(token);
        if(jwtUtil.isExpired(token)){
            filterChain.doFilter(request, response);
            return;
            //throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        String isLogout = (String) redisTemplate.opsForValue().get(token);
        if (isLogout == null || !isLogout.equals("logout")){ //로그아웃이 되지 않았다.
            UserDetails userDetails = userService.loadUserByUsername(jwtUtil.getUserId(token));

            //System.out.println(userId);
            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(userDetails, "", userDetails.getAuthorities());

            authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        }
        filterChain.doFilter(request, response);
    }
}
