package com.hospital.healthsync.systemmodule.security.jwt.jwtt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtils {




    private final String SECRET_KEY="MySuperSecretKeyForJWTTokenGenerationRequirement32Bytes!";
    private final  Long JWT_EXPIRATION_MS=86400000L;

    private final SecretKey key= Keys.hmacShaKeyFor(SECRET_KEY.getBytes());



    // Token Generation
    public String generateToken(String email) {
        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))//5min
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    //Get User From Token
    public String getEmailFromToken(String token){
        Claims claims=Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return claims.getSubject();
    }


    //
    public Date extractExpiration(String token){
        Claims claims=Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return claims.getExpiration();
    }


    //check expire token
    private Boolean isTokenExpired(String token){
        Date expiration=extractExpiration(token);


        return expiration.before(new Date());

    }





    //validation Token
    public Boolean validationToken(String token, UserDetails userDetails) {
        final String email= getEmailFromToken(token);


        return email.equals(userDetails.getUsername())
                && !isTokenExpired(token);
    }

 }

