package com.mobilecompany.servicerequest.service;

import java.util.List;
import com.mobilecompany.servicerequest.model.dto.*;

public interface ServiceRequestService {
    RepairTicketResponse submitRequest(RepairRequest request);
    RepairTicketResponse getRequest(Long ticketId);
    java.util.List<RepairTicketResponse> listRequests(Long accountId);
    RepairTicketResponse updateRequest(Long ticketId, RepairTicketUpdateRequest request);
}
