package com.skillsphere.skillexchange.controller;

import com.skillsphere.skillexchange.dto.LoginRequest;
import com.skillsphere.skillexchange.dto.LoginResponse;
import com.skillsphere.skillexchange.Entity.Users;
import com.skillsphere.skillexchange.service.UserService;
import com.skillsphere.skillexchange.security.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    public AuthController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        Users user = userService.login(request.getEmail(), request.getPassword());
        String token = jwtUtil.generateToken(user.getEmail());
        return new LoginResponse(token, "Login successful", user.getUserId());
    }
}
