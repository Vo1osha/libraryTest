package com.Library.vniirt.controller;

import com.Library.vniirt.entity.Employee;
import com.Library.vniirt.entity.Role;
import com.Library.vniirt.entity.payload.LoginRequest;
import com.Library.vniirt.entity.payload.LoginResponse;
import com.Library.vniirt.repository.EmployeeRepository;
import com.Library.vniirt.security.EmployeeUserDetails;
import com.Library.vniirt.security.EmployeeUserDetailsService;
import com.Library.vniirt.service.DefaultJwtService;
import com.Library.vniirt.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticationManager authManager;
    private final DefaultJwtService jwtService;
    private final EmployeeUserDetailsService employeeUserDetailsService;
    private final EmployeeRepository employeeRepository;
//    public AuthController(AuthenticationManager authManager, JwtService jwtService, UserDetailsServiceImpl userDetailsService) {
//        this.authManager = authManager;
//        this.jwtService = jwtService;
//        this.EmployeeUserDetailsService = userDetailsService;
//    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );

        Employee employee = employeeRepository.findByUsername(request.username())  // Изменено для Employee
                .orElseThrow();

        String token = jwtService.genererateToken(new EmployeeUserDetails(employee));

        ResponseCookie cookie = ResponseCookie.from("jwt", token)
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(86400)
                .sameSite("Lax")
                .build();


        return   ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body("Login success");
}

    // Логаут (удаление куки)
    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        ResponseCookie cookie = ResponseCookie.from("jwt", "")
                .maxAge(0)
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body("Вы вышли");
    }
}