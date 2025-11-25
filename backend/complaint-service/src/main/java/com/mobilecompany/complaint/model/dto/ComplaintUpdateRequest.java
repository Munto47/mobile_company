package com.mobilecompany.complaint.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ComplaintUpdateRequest {
    @NotBlank(message = "状态不能为空")
    private String status;
    private String resolution;
}
