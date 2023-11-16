package com.ssafy.enjoytrip.interceptor;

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

//@RequiredArgsConstructor
@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    @Value("${jwt.token.secret}")
    private String key;

    private final RedisTemplate<Object, Object> redisTemplate;
    private final UserService userService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        final String authorization = request.getHeader(HttpHeaders.AUTHORIZATION);
        //System.out.println(authorization);

        if(authorization == null || !authorization.startsWith("Bearer ")){
            filterChain.doFilter(request, response);
            return;
            //throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
        String token = authorization.split(" ")[1];
        //System.out.println(token);
        if(JWTUtil.isExpired(token, key)){
            filterChain.doFilter(request, response);
            return;
            //throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        String isLogout = (String) redisTemplate.opsForValue().get(token);
        if (isLogout == null || !isLogout.equals("logout")){ //로그아웃이 되지 않았다.
            UserDetails userDetails = userService.loadUserByUsername(JWTUtil.getUserId(token, key));

            //System.out.println(userId);
            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(userDetails, "", userDetails.getAuthorities());

            authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        }
        filterChain.doFilter(request, response);
    }
}
