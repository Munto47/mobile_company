package com.mobilecompany.billing.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mobilecompany.billing.model.dto.PaymentRequest;
import com.mobilecompany.billing.model.dto.PaymentResponse;
import com.mobilecompany.billing.model.entity.PaymentRecordEntity;
import com.mobilecompany.billing.repository.PaymentRecordMapper;
import com.mobilecompany.billing.service.BillingService;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BillingServiceImpl implements BillingService {

    private final PaymentRecordMapper paymentRecordMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PaymentResponse createPayment(PaymentRequest request) {
        PaymentRecordEntity entity = new PaymentRecordEntity();
        entity.setAccountId(request.getAccountId());
        entity.setBillId(null);
        entity.setChannel(request.getChannel());
        entity.setAmount(request.getAmount());
        entity.setStatus("SUCCESS");
        entity.setCreatedAt(LocalDateTime.now());
        paymentRecordMapper.insert(entity);
        return toResponse(entity);
    }

    @Override
    public List<PaymentResponse> listPayments(Long accountId) {
        List<PaymentRecordEntity> entities = paymentRecordMapper.selectList(
            new LambdaQueryWrapper<PaymentRecordEntity>()
                .eq(PaymentRecordEntity::getAccountId, accountId)
                .orderByDesc(PaymentRecordEntity::getCreatedAt));
        return entities.stream().map(this::toResponse).collect(Collectors.toList());
    }

    private PaymentResponse toResponse(PaymentRecordEntity entity) {
        PaymentResponse response = new PaymentResponse();
        response.setPaymentId(entity.getId());
        response.setAccountId(entity.getAccountId());
        response.setAmount(entity.getAmount());
        response.setStatus(entity.getStatus());
        return response;
    }
}
