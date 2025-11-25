package com.mobilecompany.complaint.controller;

import java.util.List;

import com.mobilecompany.common.model.ApiResponse;
import com.mobilecompany.complaint.model.dto.*;
import com.mobilecompany.complaint.service.ComplaintService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/complaints")
@Validated
@RequiredArgsConstructor
public class ComplaintController {

    private final ComplaintService complaintService;

    @PostMapping
    public ApiResponse<ComplaintResponse> submit(@Valid @RequestBody ComplaintRequest request) {
        return ApiResponse.success(complaintService.submitComplaint(request));
    }

    @GetMapping
    public ApiResponse<List<ComplaintResponse>> list(@RequestParam(value = "customerId", required = false) Long customerId) {
        return ApiResponse.success(complaintService.listComplaints(customerId));
    }

    @GetMapping("/{complaintId}")
    public ApiResponse<ComplaintResponse> detail(@PathVariable Long complaintId) {
        return ApiResponse.success(complaintService.getComplaint(complaintId));
    }

    @PatchMapping("/{complaintId}")
    public ApiResponse<ComplaintResponse> update(@PathVariable Long complaintId,
                                                 @Valid @RequestBody ComplaintUpdateRequest request) {
        return ApiResponse.success(complaintService.updateComplaint(complaintId, request));
    }

}
