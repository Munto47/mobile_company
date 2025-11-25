package com.mobilecompany.auth.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mobilecompany.auth.model.dto.AuthTokenResponse;
import com.mobilecompany.auth.model.dto.LoginRequest;
import com.mobilecompany.auth.model.dto.RegisterRequest;
import com.mobilecompany.auth.model.dto.UserProfileResponse;
import com.mobilecompany.auth.model.dto.UpdateUserRoleRequest;
import com.mobilecompany.auth.model.entity.UserEntity;
import com.mobilecompany.auth.repository.UserMapper;
import com.mobilecompany.auth.service.AuthService;
import com.mobilecompany.common.constants.ErrorCode;
import com.mobilecompany.common.exception.BusinessException;
import com.mobilecompany.common.security.JwtPayload;
import com.mobilecompany.common.security.JwtService;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private static final Set<String> ALLOWED_ROLES = Set.of("ADMIN", "CUSTOMER_SERVICE", "REPAIR", "USER");

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AuthTokenResponse register(RegisterRequest request) {
        boolean usernameExists = userMapper.selectCount(
            new LambdaQueryWrapper<UserEntity>().eq(UserEntity::getUsername, request.getUsername())) > 0;
        if (usernameExists) {
            throw new BusinessException(ErrorCode.INVALID_ARGUMENT.getCode(), "用户名已存在");
        }
        boolean emailExists = userMapper.selectCount(
            new LambdaQueryWrapper<UserEntity>().eq(UserEntity::getEmail, request.getEmail())) > 0;
        if (emailExists) {
            throw new BusinessException(ErrorCode.INVALID_ARGUMENT.getCode(), "邮箱已被注册");
        }
        UserEntity entity = new UserEntity();
        entity.setUsername(request.getUsername());
        entity.setEmail(request.getEmail());
        entity.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        entity.setRole("USER");
        userMapper.insert(entity);
        return buildToken(entity);
    }

    @Override
    public AuthTokenResponse login(LoginRequest request) {
        UserEntity entity = userMapper.selectOne(
            new LambdaQueryWrapper<UserEntity>().eq(UserEntity::getUsername, request.getUsername()));
        if (entity == null || !passwordEncoder.matches(request.getPassword(), entity.getPasswordHash())) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED.getCode(), "用户名或密码错误");
        }
        return buildToken(entity);
    }

    @Override
    public UserProfileResponse profile(Long userId) {
        UserEntity entity = userMapper.selectById(userId);
        if (entity == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        return toResponse(entity);
    }

    public UserProfileResponse profile(JwtPayload payload) {
        return profile(payload.getUserId());
    }

    @Override
    public List<UserProfileResponse> listUsers() {
        return userMapper.selectList(null).stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UserProfileResponse updateRole(Long userId, UpdateUserRoleRequest request) {
        if (!ALLOWED_ROLES.contains(request.getRole())) {
            throw new BusinessException(ErrorCode.INVALID_ARGUMENT.getCode(), "非法角色");
        }
        UserEntity entity = userMapper.selectById(userId);
        if (entity == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        entity.setRole(request.getRole());
        userMapper.updateById(entity);
        return toResponse(entity);
    }

    private AuthTokenResponse buildToken(UserEntity entity) {
        AuthTokenResponse response = new AuthTokenResponse();
        response.setToken(jwtService.generateToken(entity.getId(), entity.getUsername(), entity.getRole()));
        return response;
    }

    private UserProfileResponse toResponse(UserEntity entity) {
        UserProfileResponse response = new UserProfileResponse();
        response.setId(entity.getId());
        response.setUsername(entity.getUsername());
        response.setEmail(entity.getEmail());
        response.setRole(entity.getRole());
        return response;
    }
}
