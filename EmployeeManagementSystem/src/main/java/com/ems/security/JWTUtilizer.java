package com.ems.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JWTUtilizer {
     private final String SECRET_KEY_STRING = "ef0d81820b0abaf2db148c0eadfd862612be41be6664117ab551b3e29ce32441";
     private final SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY_STRING.getBytes());

     public String generateJWTToken(String username, String role){
         Map<String,Object> mp = new HashMap<>();
         mp.put("username",username);
         mp.put("role",role);
         return Jwts.builder()
                 .setClaims(mp)
                 .setSubject(username)
                 .setIssuedAt(new Date())
                 .setExpiration(new Date(System.currentTimeMillis()+1000*60*60*2))
                 .signWith(key, SignatureAlgorithm.HS256)
                 .compact();
     }

     public Map<String, String> validateToken(String token){
         Map<String,String> mp = new HashMap<>();
         try{
             Claims c = Jwts.parserBuilder()
                     .setSigningKey(key)
                     .build()
                     .parseClaimsJws(token)
                     .getBody();
             mp.put("username",c.get("username",String.class));
             mp.put("role",c.get("role",String.class));
         }
         catch (ExpiredJwtException e){
             mp.put("code","404");
             mp.put("error","token expire, please login again");

         }
         return mp;
     }
}
