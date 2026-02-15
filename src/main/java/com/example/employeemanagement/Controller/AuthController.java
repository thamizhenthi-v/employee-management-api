package com.example.employeemanagement.Controller;

import com.example.employeemanagement.Security.JwtUtil;
import com.example.employeemanagement.Service.UserService;
import com.example.employeemanagement.models.AppUser;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserService service;

    public AuthController(AuthenticationManager authenticationManager,
                          JwtUtil jwtUtil,UserService service) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.service=service;
    }
    @PostMapping("/register")
    public AppUser register(@RequestBody AppUser user) {
        return service.save(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody AppUser request) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getUsername(),
                                request.getPassword()
                        )
                );

        // 🔹 Get role from authenticated user
        String role = authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElse("ROLE_USER");

        return jwtUtil.generateToken(request.getUsername(), role);
    }
}









