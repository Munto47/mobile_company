package com.mobilecompany.servicerequest.service.impl;

import com.mobilecompany.common.constants.ErrorCode;
import com.mobilecompany.common.exception.BusinessException;
import com.mobilecompany.servicerequest.model.dto.RepairRequest;
import com.mobilecompany.servicerequest.model.dto.RepairTicketResponse;
import com.mobilecompany.servicerequest.model.dto.RepairTicketUpdateRequest;
import com.mobilecompany.servicerequest.model.entity.RepairTicketEntity;
import com.mobilecompany.servicerequest.repository.RepairTicketMapper;
import com.mobilecompany.servicerequest.service.ServiceRequestService;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ServiceRequestServiceImpl implements ServiceRequestService {

    private final RepairTicketMapper repairTicketMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RepairTicketResponse submitRequest(RepairRequest request) {
        RepairTicketEntity entity = new RepairTicketEntity();
        entity.setAccountId(request.getAccountId());
        entity.setDeviceModel(request.getDeviceModel());
        entity.setDescription(request.getDescription());
        entity.setStatus("PENDING");
        entity.setAssignedEngineer(null);
        entity.setCreatedAt(LocalDateTime.now());
        repairTicketMapper.insert(entity);
        return toResponse(entity);
    }

    @Override
    public RepairTicketResponse getRequest(Long ticketId) {
        RepairTicketEntity entity = repairTicketMapper.selectById(ticketId);
        if (entity == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        return toResponse(entity);
    }

    @Override
    public List<RepairTicketResponse> listRequests(Long accountId) {
        com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<RepairTicketEntity> wrapper =
            new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<RepairTicketEntity>()
                .orderByDesc(RepairTicketEntity::getCreatedAt)
                .last("limit 100");
        if (accountId != null) {
            wrapper.eq(RepairTicketEntity::getAccountId, accountId);
        }
        return repairTicketMapper.selectList(wrapper)
            .stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RepairTicketResponse updateRequest(Long ticketId, RepairTicketUpdateRequest request) {
        RepairTicketEntity entity = repairTicketMapper.selectById(ticketId);
        if (entity == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        if (request.getStatus() != null) {
            entity.setStatus(request.getStatus());
        }
        if (request.getAssignedEngineer() != null) {
            entity.setAssignedEngineer(request.getAssignedEngineer());
        }
        repairTicketMapper.updateById(entity);
        return toResponse(entity);
    }

    private RepairTicketResponse toResponse(RepairTicketEntity entity) {
        RepairTicketResponse response = new RepairTicketResponse();
        response.setTicketId(entity.getId());
        response.setAccountId(entity.getAccountId());
        response.setDeviceModel(entity.getDeviceModel());
        response.setDescription(entity.getDescription());
        response.setStatus(entity.getStatus());
        response.setAssignedEngineer(entity.getAssignedEngineer());
        response.setCreatedAt(entity.getCreatedAt());
        return response;
    }
}
