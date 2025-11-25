package com.mobilecompany.customer.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mobilecompany.common.constants.ErrorCode;
import com.mobilecompany.common.exception.BusinessException;
import com.mobilecompany.customer.model.dto.AccountRequest;
import com.mobilecompany.customer.model.dto.AccountResponse;
import com.mobilecompany.customer.model.entity.AccountEntity;
import com.mobilecompany.customer.model.entity.CustomerEntity;
import com.mobilecompany.customer.repository.AccountMapper;
import com.mobilecompany.customer.repository.CustomerMapper;
import com.mobilecompany.customer.service.CustomerService;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerMapper customerMapper;
    private final AccountMapper accountMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AccountResponse createAccount(AccountRequest request) {
        CustomerEntity customer = customerMapper.selectOne(
            new LambdaQueryWrapper<CustomerEntity>().eq(CustomerEntity::getIdNumber, request.getIdNumber()));
        if (customer == null) {
            customer = new CustomerEntity();
            customer.setName(request.getCustomerName());
            customer.setIdNumber(request.getIdNumber());
            customer.setContactNumber(request.getContactNumber());
            customerMapper.insert(customer);
        } else if (StringUtils.hasText(request.getContactNumber()) &&
            !Objects.equals(request.getContactNumber(), customer.getContactNumber())) {
            customer.setContactNumber(request.getContactNumber());
            customerMapper.updateById(customer);
        }

        AccountEntity account = new AccountEntity();
        account.setCustomerId(customer.getId());
        account.setPlanCode(request.getPlanCode());
        account.setStatus("PENDING");
        account.setActivatedAt(null);
        account.setCreatedAt(LocalDateTime.now());
        accountMapper.insert(account);

        return toResponse(account, customer.getName());
    }

    @Override
    public AccountResponse getAccount(Long accountId) {
        AccountEntity account = accountMapper.selectById(accountId);
        if (account == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        CustomerEntity customer = customerMapper.selectById(account.getCustomerId());
        return toResponse(account, customer != null ? customer.getName() : "");
    }

    @Override
    public List<AccountResponse> listAccounts(Long customerId) {
        List<AccountEntity> accounts = accountMapper.selectList(
            new LambdaQueryWrapper<AccountEntity>().eq(AccountEntity::getCustomerId, customerId));
        CustomerEntity customer = customerMapper.selectById(customerId);
        String customerName = customer != null ? customer.getName() : "";
        return accounts.stream().map(account -> toResponse(account, customerName)).collect(Collectors.toList());
    }

    private AccountResponse toResponse(AccountEntity account, String customerName) {
        AccountResponse resp = new AccountResponse();
        resp.setAccountId(account.getId());
        resp.setPlanCode(account.getPlanCode());
        resp.setStatus(account.getStatus());
        resp.setCustomerName(customerName);
        return resp;
    }
}
