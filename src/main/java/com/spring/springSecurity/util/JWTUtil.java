package com.spring.springSecurity.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JWTUtil {
    private final String SECRET_KEY = "45b5bd0e601d3b775c85b715972bffbd34f6aab9f438d32b2c9bffdac9a17bff";
    private final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
   private final long EXPIRATION_TIME = 1000*60*60;
    public String generateToken(String userName){
          return Jwts.builder()
                  .setSubject(userName)
                  .setIssuedAt(new Date())
                  .setExpiration(new Date(System.currentTimeMillis()+ EXPIRATION_TIME ))
                  .signWith(key, SignatureAlgorithm.HS256)
                  .compact();
    }
    public String extractUsername(String token){
          return extractClaims(token).getSubject();
    }

    private Claims extractClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean validateToken(String userName, UserDetails userDetails,String token) {
        //TODO - check if username is same as username in userDetails
        return userName.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        return extractClaims(token).getExpiration().before(new Date());
    }
}
