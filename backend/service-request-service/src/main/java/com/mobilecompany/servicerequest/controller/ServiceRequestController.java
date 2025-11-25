package com.mobilecompany.servicerequest.controller;

import java.util.List;

import com.mobilecompany.common.model.ApiResponse;
import com.mobilecompany.servicerequest.model.dto.*;
import com.mobilecompany.servicerequest.service.ServiceRequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/service-requests")
@Validated
@RequiredArgsConstructor
public class ServiceRequestController {

    private final ServiceRequestService serviceRequestService;

    @PostMapping
    public ApiResponse<RepairTicketResponse> submit(@Valid @RequestBody RepairRequest request) {
        return ApiResponse.success(serviceRequestService.submitRequest(request));
    }

    @GetMapping
    public ApiResponse<List<RepairTicketResponse>> list(@RequestParam(value = "accountId", required = false) Long accountId) {
        return ApiResponse.success(serviceRequestService.listRequests(accountId));
    }

    @GetMapping("/{ticketId}")
    public ApiResponse<RepairTicketResponse> detail(@PathVariable Long ticketId) {
        return ApiResponse.success(serviceRequestService.getRequest(ticketId));
    }

    @PatchMapping("/{ticketId}")
    public ApiResponse<RepairTicketResponse> update(@PathVariable Long ticketId,
                                                    @RequestBody RepairTicketUpdateRequest request) {
        return ApiResponse.success(serviceRequestService.updateRequest(ticketId, request));
    }

}
