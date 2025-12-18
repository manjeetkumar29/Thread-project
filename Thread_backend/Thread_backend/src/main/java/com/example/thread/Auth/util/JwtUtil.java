package com.example.thread.Auth.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.example.thread.User.model.User;
import com.example.thread.User.repo.UserRepo;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtUtil {
    @Autowired
    private UserRepo userRepo;

    @Value("${jwt.secret:change-this-secret-key-in-production}")
    private String SECRET_KEY;

    private static final int TOKEN_VALIDITY = 3600 * 5;

    public String getUsernameFromToken(String token) {
        return getClaimFromToken(token, Claims::getSubject);
    }

    public <T> T getClaimFromToken(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = getAllClaimsFromToken(token);
        return claimsResolver.apply(claims);
    }

    private Claims getAllClaimsFromToken(String token) {
        return Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token).getBody();
    }

    public Boolean validateToken(String token, UserDetails userDetails) {
        final String username = getUsernameFromToken(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    private Boolean isTokenExpired(String token) {
        final Date expiration = getExpirationDateFromToken(token);
        return expiration.before(new Date());
    }

    public Date getExpirationDateFromToken(String token) {
        return getClaimFromToken(token, Claims::getExpiration);
    }

    public String generateToken(UserDetails userDetails) {

        Map<String, Object> claims = new HashMap<>();

        User user = userRepo.findByUserName(userDetails.getUsername());
        // Token Validity = 18 sec
        // EXpiration = 5 hrs
        // List<String> roles = new ArrayList<>();
        // userDetails.getAuthorities().forEach(r -> {
        // roles.add(new String(r.getAuthority()));
        // });

        String userProfile = user.getProfileImage();
        String userName = user.getUserName();
        String userFullName = user.getUserFullName();
        claims.put("roles", user.getRole());
        claims.put("userName", userName);
        claims.put("userFullName", userFullName);
        claims.put("userProfileImage", userProfile);
        claims.put("email", user.getEmail());
        // claims.put("userPassword", user.getUserPassword());

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + TOKEN_VALIDITY * 1000))
                .signWith(SignatureAlgorithm.HS512, SECRET_KEY)
                .compact();
    }
}
