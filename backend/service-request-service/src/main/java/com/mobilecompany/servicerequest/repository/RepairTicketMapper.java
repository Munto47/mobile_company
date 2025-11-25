package com.mobilecompany.servicerequest.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mobilecompany.servicerequest.model.entity.RepairTicketEntity;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RepairTicketMapper extends BaseMapper<RepairTicketEntity> {
}
