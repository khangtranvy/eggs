package com.example.eggs.api;

import com.example.eggs.dto.ApiResponse;
import com.example.eggs.dto.AuthResponse;
import com.example.eggs.dto.LoginRequest;
import com.example.eggs.service.NguoiDungService;
import com.example.eggs.service.TokenService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:8081")
public class AuthController {

    private final NguoiDungService nguoiDungService;
    private final TokenService tokenService;

    public AuthController(NguoiDungService nguoiDungService, TokenService tokenService) {
        this.nguoiDungService = nguoiDungService;
        this.tokenService = tokenService;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request, HttpServletResponse httpResponse) {
        AuthResponse response = nguoiDungService.authenticate(request);
        String token = tokenService.createToken(response.getUsername());
        response.setToken(token);

        // Set JWT token as HTTP-only cookie
        Cookie cookie = new Cookie("jwt_token", token);
        cookie.setHttpOnly(true);
        cookie.setSecure(false); // Set to true in production with HTTPS
        cookie.setPath("/");
        cookie.setMaxAge(86400); // 24 hours
        httpResponse.addCookie(cookie);

        ApiResponse<AuthResponse> apiResponse = ApiResponse.success(200, "Đăng nhập thành công", response);
        return ResponseEntity.ok(apiResponse);
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout(HttpServletRequest request, HttpServletResponse response) {
        // Clear JWT cookie
        Cookie cookie = new Cookie("jwt_token", "");
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/");
        cookie.setMaxAge(0); // Expire immediately
        response.addCookie(cookie);

        ApiResponse<Void> apiResponse = ApiResponse.success(200, "Đăng xuất thành công", null);
        return ResponseEntity.ok(apiResponse);
    }
}
