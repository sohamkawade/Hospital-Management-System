package com.hospital.hospitalManagementSystem.controllers;

import com.hospital.hospitalManagementSystem.dto.LoginRequestDto;
import com.hospital.hospitalManagementSystem.dto.LoginResponseDto;
import com.hospital.hospitalManagementSystem.dto.SignUpRequestDto;
import com.hospital.hospitalManagementSystem.dto.SignupResponseDto;
import com.hospital.hospitalManagementSystem.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto) {
        return ResponseEntity.ok(authService.login(loginRequestDto));
    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDto> signup(@RequestBody SignUpRequestDto signupRequestDto) {
        return ResponseEntity.ok(authService.signup(signupRequestDto));
    }

    @PostMapping("/signup/doctor")
    public ResponseEntity<SignupResponseDto> signupDoctor(@RequestBody SignUpRequestDto signupRequestDto) {
        return ResponseEntity.ok(authService.signupDoctor(signupRequestDto));
    }

    @GetMapping("/login-success")
    public ResponseEntity<Map<String, Object>> loginSuccess(HttpServletRequest request) {
        Map<String, Object> response = new HashMap<>();
        
        // Get user info from URL parameters
        String id = request.getParameter("id");
        String name = request.getParameter("name");
        
        response.put("id", id != null ? Long.parseLong(id) : null);
        response.put("name", name);
        response.put("status", "success");
        
        return ResponseEntity.ok(response);
    }
}