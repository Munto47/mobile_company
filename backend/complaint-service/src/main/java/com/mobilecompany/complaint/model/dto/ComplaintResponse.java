package com.mobilecompany.complaint.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ComplaintResponse {
    private Long complaintId;
    private Long customerId;
    private String category;
    private String content;
    private String status;
    private String resolution;
    private java.time.LocalDateTime createdAt;
}
