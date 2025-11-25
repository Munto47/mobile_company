package com.mobilecompany.common.config;

import com.mobilecompany.common.security.JwtProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(JwtProperties.class)
public class CommonAutoConfiguration {
    // Reserved for shared beans (object mapper customizers, etc.)
}
