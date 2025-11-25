package com.mobilecompany.servicerequest.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RepairTicketResponse {
    private Long ticketId;
    private Long accountId;
    private String deviceModel;
    private String description;
    private String status;
    private String assignedEngineer;
    private java.time.LocalDateTime createdAt;
}
