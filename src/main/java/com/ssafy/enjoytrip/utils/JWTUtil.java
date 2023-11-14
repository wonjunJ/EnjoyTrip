package com.ssafy.enjoytrip.utils;

import com.ssafy.enjoytrip.config.RedisRepositoryConfig;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;

@Component
@RequiredArgsConstructor
public class JWTUtil {

    private final RedisTemplate<Object, Object> redisTemplate;

    @Value("${jwt.token.secret}")
    private String key;

    private static final Long expireTimeMs = 1000 * 60 * 60L; //1시간 설정

    public static String getUserId(String token, String secretKey){
        return Jwts.parserBuilder().setSigningKey(secretKey).build().parseClaimsJws(token)
                .getBody().get("userId", String.class);
    }

    public static boolean isExpired(String token, String secretKey){
        return Jwts.parserBuilder().setSigningKey(secretKey).build().parseClaimsJws(token)
                .getBody().getExpiration().before(new Date());
    }

    public Date getExpiration(String token){
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token)
                .getBody().getExpiration();
    }

    public String createAndGetToken(String userId){
        Claims claims = Jwts.claims();
        claims.put("userId", userId);

        String token = Jwts.builder()
                .setClaims(claims)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + expireTimeMs))
                .signWith(SignatureAlgorithm.HS256, key)
                .compact();

        Instant start = new Date().toInstant(); //Date객체를 Duration객체로 만들기 위해 선언
        Instant end = getExpiration(token).toInstant(); //Date객체를 Duration객체로 만들기 위해 선언
        redisTemplate.opsForValue().set("RT:" + userId, token, Duration.between(start, end));
        return token;
    }

    public void doLogout(String userId){
        if(redisTemplate.opsForValue().get("RT:"+userId) != null){
            String token = (String) redisTemplate.opsForValue().get("RT:"+userId);
            Instant start = new Date().toInstant();
            Instant end = getExpiration(token).toInstant();
            redisTemplate.delete("RT:"+userId);
            redisTemplate.opsForValue().set(token, "logout", Duration.between(start, end));
        }
    }
}
