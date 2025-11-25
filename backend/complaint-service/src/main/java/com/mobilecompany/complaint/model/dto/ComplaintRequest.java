package com.mobilecompany.complaint.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ComplaintRequest {
    @NotNull(message = "客户ID不能为空")
    private Long customerId;
    @NotBlank(message = "投诉类型不能为空")
    private String category;
    @NotBlank(message = "投诉内容不能为空")
    private String content;
}