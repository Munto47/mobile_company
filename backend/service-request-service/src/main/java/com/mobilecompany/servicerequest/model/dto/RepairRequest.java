package com.mobilecompany.servicerequest.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RepairRequest {
    @NotNull(message = "账户ID不能为空")
    private Long accountId;
    @NotBlank(message = "设备型号不能为空")
    private String deviceModel;
    @NotBlank(message = "故障描述不能为空")
    private String description;
}