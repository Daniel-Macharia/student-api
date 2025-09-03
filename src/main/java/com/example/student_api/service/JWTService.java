package com.example.student_api.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JWTService {
    @Value("${student.secret-key}")
    private String secretKey;

    public String generateToken(UserDetails user)
    {
        Map<String, Object> claims = new HashMap<>();

        return Jwts.builder()
                .claims()
                .add(claims)
                .subject(user.getUsername() )
                .issuer("STUDENT_MIS")
                .issuedAt(new Date(System.currentTimeMillis()) )
                .expiration( new Date(System.currentTimeMillis() + ( 60 * 60 * 1000) ) )
                .and()
                .signWith(generateKey())
                .compact();
    }

    private SecretKey generateKey()
    {
        return Keys.hmacShaKeyFor(getSecretKey().getBytes());
    }

    private String getSecretKey()
    {

        return this.secretKey;
    }

    public String extractUsername(String jwtToken)
    {
        System.out.println("jwtToken = " + jwtToken);
        String username = extractClaims(jwtToken, Claims::getSubject );
        System.out.println("username = " + username);
        return username;
    }

    private <T> T extractClaims(String jwtToken, Function<Claims, T> claimResolver )
    {
        Claims claims = extractClaims(jwtToken);

        return claimResolver.apply(claims);
    }

    private Claims extractClaims( String jwtToken )
    {
        return Jwts.parser()
                .verifyWith(generateKey())
                .build()
                .parseSignedClaims( jwtToken )
                .getPayload();

    }

    public boolean isTokenValid( String jwtToken, UserDetails user )
    {
        final String username = extractUsername(jwtToken);

        return ( username.equals( user.getUsername() ) && !isTokenExpired(jwtToken) );
    }

    public boolean isTokenExpired(String jwtToken)
    {
        return extractExpiration( jwtToken ).before(  new Date() );
    }

    private Date extractExpiration(String jwtToken)
    {
        return extractClaims( jwtToken, Claims::getExpiration );
    }
}
