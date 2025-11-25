package com.mobilecompany.auth.controller;

import com.mobilecompany.common.model.ApiResponse;
import com.mobilecompany.auth.model.dto.*;
import com.mobilecompany.auth.service.AuthService;
import com.mobilecompany.common.security.JwtPayload;
import com.mobilecompany.common.security.JwtService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@Validated
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    @PostMapping("/register")
    public ApiResponse<AuthTokenResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ApiResponse.success(authService.register(request));
    }

    @PostMapping("/login")
    public ApiResponse<AuthTokenResponse> login(@Valid @RequestBody LoginRequest request) {
        return ApiResponse.success(authService.login(request));
    }

    @GetMapping("/users")
    public ApiResponse<java.util.List<UserProfileResponse>> listUsers() {
        return ApiResponse.success(authService.listUsers());
    }

    @PatchMapping("/users/{userId}/role")
    public ApiResponse<UserProfileResponse> updateRole(
        @PathVariable Long userId,
        @Valid @RequestBody UpdateUserRoleRequest request) {
        return ApiResponse.success(authService.updateRole(userId, request));
    }

    @GetMapping("/profile/{userId}")
    public ApiResponse<UserProfileResponse> profile(@PathVariable Long userId) {
        return ApiResponse.success(authService.profile(userId));
    }

    @GetMapping("/me")
    public ApiResponse<UserProfileResponse> me(
        @RequestHeader(value = "X-User-Id", required = false) Long userId,
        @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authorization) {
        if (userId != null) {
            return ApiResponse.success(authService.profile(userId));
        }
        if (authorization != null && authorization.startsWith("Bearer ")) {
            String token = authorization.substring(7);
            JwtPayload payload = jwtService.parseToken(token);
            return ApiResponse.success(authService.profile(payload));
        }
        return ApiResponse.error("UNAUTHORIZED", "缺少有效令牌");
    }

}
