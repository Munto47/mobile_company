package com.mobilecompany.auth.config;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mobilecompany.auth.model.entity.UserEntity;
import com.mobilecompany.auth.repository.UserMapper;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AdminInitializer {

    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.init.admin.username:admin}")
    private String adminUsername;

    @Value("${app.init.admin.password:admin123}")
    private String adminPassword;

    @PostConstruct
    public void init() {
        Long exists = userMapper.selectCount(
            new LambdaQueryWrapper<UserEntity>().eq(UserEntity::getUsername, adminUsername));
        if (exists != null && exists > 0) {
            return;
        }
        UserEntity admin = new UserEntity();
        admin.setUsername(adminUsername);
        admin.setEmail(adminUsername + "@example.com");
        admin.setPasswordHash(passwordEncoder.encode(adminPassword));
        admin.setRole("ADMIN");
        userMapper.insert(admin);
        log.warn("Created default admin user '{}' with default password, please change it.", adminUsername);
    }
}
