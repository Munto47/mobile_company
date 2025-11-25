package com.mobilecompany.customer.controller;

import java.util.List;

import com.mobilecompany.common.model.ApiResponse;
import com.mobilecompany.customer.model.dto.*;
import com.mobilecompany.customer.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
@Validated
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ApiResponse<AccountResponse> create(@Valid @RequestBody AccountRequest request) {
        return ApiResponse.success(customerService.createAccount(request));
    }

    @GetMapping("/{accountId}")
    public ApiResponse<AccountResponse> detail(@PathVariable Long accountId) {
        return ApiResponse.success(customerService.getAccount(accountId));
    }

    @GetMapping("/{customerId}/accounts")
    public ApiResponse<List<AccountResponse>> list(@PathVariable Long customerId) {
        return ApiResponse.success(customerService.listAccounts(customerId));
    }

}
