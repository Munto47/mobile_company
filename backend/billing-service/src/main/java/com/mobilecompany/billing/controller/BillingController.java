package com.mobilecompany.billing.controller;

import java.util.List;

import com.mobilecompany.common.model.ApiResponse;
import com.mobilecompany.billing.model.dto.*;
import com.mobilecompany.billing.service.BillingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/billing")
@Validated
@RequiredArgsConstructor
public class BillingController {

    private final BillingService billingService;

    @PostMapping("/payments")
    public ApiResponse<PaymentResponse> createPayment(@Valid @RequestBody PaymentRequest request) {
        return ApiResponse.success(billingService.createPayment(request));
    }

    @GetMapping("/accounts/{accountId}/payments")
    public ApiResponse<List<PaymentResponse>> listPayments(@PathVariable Long accountId) {
        return ApiResponse.success(billingService.listPayments(accountId));
    }

}
