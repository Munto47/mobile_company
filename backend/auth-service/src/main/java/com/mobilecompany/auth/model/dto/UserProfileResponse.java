package com.mobilecompany.auth.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UserProfileResponse {
    private Long id;
    private String username;
    private String email;
    private String role;
}