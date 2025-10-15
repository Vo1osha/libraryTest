package com.Library.vniirt.service;

import com.Library.vniirt.security.EmployeeUserDetails;
import io.jsonwebtoken.Claims;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

public interface JwtService {

    String genererateToken(String username, UserDetails userDetails);

    Claims parseToken(String token);

    boolean validateToken(String token);



}
