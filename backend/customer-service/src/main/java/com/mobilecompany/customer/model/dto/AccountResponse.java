package com.mobilecompany.customer.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class AccountResponse {
    private Long accountId;
    private String customerName;
    private String planCode;
    private String status;
}