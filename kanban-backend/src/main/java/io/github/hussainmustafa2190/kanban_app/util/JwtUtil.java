package io.github.hussainmustafa2190.kanban_app.util;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private final String SECRET_STRING = "a-very-long-and-secure-secret-key-that-you-should-change"; // TODO: Move to properties
    
    private final Key SECRET_KEY = Keys.hmacShaKeyFor(SECRET_STRING.getBytes(StandardCharsets.UTF_8));

public String generateToken(UserDetails userDetails) {
    return Jwts.builder()
            .setSubject(userDetails.getUsername()) // The user
            .setIssuedAt(new Date(System.currentTimeMillis())) // When it was made
            .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10 hours
            .signWith(SECRET_KEY, SignatureAlgorithm.HS256) // Sign it
            .compact();
}

private Claims extractAllClaims(String token) {
    return Jwts.parserBuilder() // Use the new parser builder
                .setSigningKey(SECRET_KEY) // Use the KEY object
                .build()
                .parseClaimsJws(token)
                .getBody();
}

public <T> T extractClaim(String token, java.util.function.Function<Claims, T> claimsResolver) {
    final Claims claims = extractAllClaims(token);
    return claimsResolver.apply(claims);
}

public String extractUsername(String token) {
    return extractClaim(token, Claims::getSubject);

}

private Boolean isTokenExpired(String token) {
    return extractClaim(token, Claims::getExpiration).before(new Date());

}
public Boolean validateToken(String token, UserDetails userDetails) {
    final String username = extractUsername(token);
    return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
}


}
