package com.mobilecompany.common.security;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "app.jwt")
public class JwtProperties {

    /**
     * HMAC 密钥，默认值仅用于本地开发，正式环境请通过环境变量覆盖。
     */
    private String secret = "mobile-company-secret-key";

    /**
     * Token 有效期（分钟）。
     */
    private long expirationMinutes = 720;
}
