package com.mobilecompany.auth.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class AuthTokenResponse {
    private String token;
}