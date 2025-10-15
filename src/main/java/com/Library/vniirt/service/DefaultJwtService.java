package com.Library.vniirt.service;

import com.Library.vniirt.config.JwtConfig;
import com.Library.vniirt.entity.Employee;
import com.Library.vniirt.entity.Role;
import com.Library.vniirt.security.EmployeeUserDetails;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Collection;
import java.util.Date;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class DefaultJwtService {

    private  SecretKey SecretKey;
    private final JwtConfig jwtConfig;
    @PostConstruct
    public void init(){

        this.SecretKey = Keys.hmacShaKeyFor(jwtConfig.getSecret().getBytes(StandardCharsets.UTF_8));
    }


    public String genererateToken(UserDetails userDetails) {
//        Employee employee = ((EmployeeUserDetails) userDetails).getEmployee();
//        Set<String> roles = employee.getRoles().stream()
//                .map(Role::getName)
//                .collect(Collectors.toSet());
// хотел роли в токен


        return Jwts.builder()
                .subject(userDetails.getUsername())
                // .claim("roles", roles)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + jwtConfig.getExpiration() ))
                .signWith(SecretKey , Jwts.SIG.HS256)
                .compact();
    }


    public String extractUsername(String token) {
        return Jwts.parser()
                .verifyWith(SecretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }



    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        return Jwts.parser()
                .verifyWith(SecretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getExpiration()
                .before(new Date());
    }
}
