package com.mobilecompany.servicerequest.model.dto;

import lombok.Data;

@Data
public class RepairTicketUpdateRequest {
    private String status;
    private String assignedEngineer;
}
