package com.mobilecompany.complaint.service;

import java.util.List;
import com.mobilecompany.complaint.model.dto.*;

public interface ComplaintService {
    ComplaintResponse submitComplaint(ComplaintRequest request);
    ComplaintResponse getComplaint(Long complaintId);
    java.util.List<ComplaintResponse> listComplaints(Long customerId);
    ComplaintResponse updateComplaint(Long complaintId, ComplaintUpdateRequest request);
}
