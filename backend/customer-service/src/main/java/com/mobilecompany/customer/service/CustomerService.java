package com.mobilecompany.customer.service;

import java.util.List;
import com.mobilecompany.customer.model.dto.*;

public interface CustomerService {
    AccountResponse createAccount(AccountRequest request);
    AccountResponse getAccount(Long accountId);
    List<AccountResponse> listAccounts(Long customerId);
}