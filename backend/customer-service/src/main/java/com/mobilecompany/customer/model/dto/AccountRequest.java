package com.mobilecompany.customer.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class AccountRequest {
    @NotBlank(message = "客户姓名不能为空")
    private String customerName;
    @NotBlank(message = "证件号码不能为空")
    private String idNumber;
    @NotBlank(message = "套餐不能为空")
    private String planCode;
    private String contactNumber;
}