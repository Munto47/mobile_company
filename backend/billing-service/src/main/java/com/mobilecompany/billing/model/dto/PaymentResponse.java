package com.mobilecompany.billing.model.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import lombok.Data;

@Data
public class PaymentResponse {
    private Long paymentId;
    private Long accountId;
    private String status;
    private BigDecimal amount;
}
