package com.mobilecompany.customer.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mobilecompany.customer.model.entity.CustomerEntity;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CustomerMapper extends BaseMapper<CustomerEntity> {
}
