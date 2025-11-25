package com.mobilecompany.auth.service;

import com.mobilecompany.auth.model.dto.AuthTokenResponse;
import com.mobilecompany.auth.model.dto.LoginRequest;
import com.mobilecompany.auth.model.dto.RegisterRequest;
import com.mobilecompany.auth.model.dto.UserProfileResponse;
import com.mobilecompany.auth.model.dto.UpdateUserRoleRequest;
import com.mobilecompany.common.security.JwtPayload;

public interface AuthService {
    AuthTokenResponse register(RegisterRequest request);
    AuthTokenResponse login(LoginRequest request);
    UserProfileResponse profile(Long userId);
    UserProfileResponse profile(JwtPayload payload);
    java.util.List<UserProfileResponse> listUsers();
    UserProfileResponse updateRole(Long userId, UpdateUserRoleRequest request);
}
