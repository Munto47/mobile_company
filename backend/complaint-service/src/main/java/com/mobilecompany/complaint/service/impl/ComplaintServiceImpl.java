package com.mobilecompany.complaint.service.impl;

import com.mobilecompany.common.constants.ErrorCode;
import com.mobilecompany.common.exception.BusinessException;
import com.mobilecompany.complaint.model.dto.ComplaintRequest;
import com.mobilecompany.complaint.model.dto.ComplaintResponse;
import com.mobilecompany.complaint.model.dto.ComplaintUpdateRequest;
import com.mobilecompany.complaint.model.entity.ComplaintEntity;
import com.mobilecompany.complaint.repository.ComplaintMapper;
import com.mobilecompany.complaint.service.ComplaintService;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ComplaintServiceImpl implements ComplaintService {

    private final ComplaintMapper complaintMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ComplaintResponse submitComplaint(ComplaintRequest request) {
        ComplaintEntity entity = new ComplaintEntity();
        entity.setCustomerId(request.getCustomerId());
        entity.setCategory(request.getCategory());
        entity.setContent(request.getContent());
        entity.setStatus("OPEN");
        entity.setCreatedAt(LocalDateTime.now());
        complaintMapper.insert(entity);
        return toResponse(entity);
    }

    @Override
    public ComplaintResponse getComplaint(Long complaintId) {
        ComplaintEntity entity = complaintMapper.selectById(complaintId);
        if (entity == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        return toResponse(entity);
    }

    @Override
    public List<ComplaintResponse> listComplaints(Long customerId) {
        com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<ComplaintEntity> wrapper =
            new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<ComplaintEntity>()
                .orderByDesc(ComplaintEntity::getCreatedAt)
                .last("limit 100");
        if (customerId != null) {
            wrapper.eq(ComplaintEntity::getCustomerId, customerId);
        }
        return complaintMapper.selectList(wrapper)
            .stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ComplaintResponse updateComplaint(Long complaintId, ComplaintUpdateRequest request) {
        ComplaintEntity entity = complaintMapper.selectById(complaintId);
        if (entity == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        entity.setStatus(request.getStatus());
        entity.setResolution(request.getResolution());
        complaintMapper.updateById(entity);
        return toResponse(entity);
    }

    private ComplaintResponse toResponse(ComplaintEntity entity) {
        ComplaintResponse response = new ComplaintResponse();
        response.setComplaintId(entity.getId());
        response.setCustomerId(entity.getCustomerId());
        response.setCategory(entity.getCategory());
        response.setContent(entity.getContent());
        response.setStatus(entity.getStatus());
        response.setResolution(entity.getResolution());
        response.setCreatedAt(entity.getCreatedAt());
        return response;
    }
}
