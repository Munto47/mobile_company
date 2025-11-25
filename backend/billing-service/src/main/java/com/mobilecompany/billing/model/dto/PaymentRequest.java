package com.mobilecompany.billing.model.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import lombok.Data;

@Data
public class PaymentRequest {
    @NotNull(message = "账户ID不能为空")
    private Long accountId;
    @NotBlank(message = "支付渠道不能为空")
    private String channel;
    @NotNull(message = "支付金额不能为空")
    private BigDecimal amount;
}
