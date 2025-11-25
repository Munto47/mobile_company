package com.mobilecompany.billing.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mobilecompany.billing.model.entity.PaymentRecordEntity;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PaymentRecordMapper extends BaseMapper<PaymentRecordEntity> {
}
