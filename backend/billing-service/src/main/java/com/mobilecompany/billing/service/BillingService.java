package com.mobilecompany.billing.service;

import java.util.List;
import com.mobilecompany.billing.model.dto.*;

public interface BillingService {
    PaymentResponse createPayment(PaymentRequest request);
    List<PaymentResponse> listPayments(Long accountId);
}