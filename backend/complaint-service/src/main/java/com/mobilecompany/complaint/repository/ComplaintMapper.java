package com.mobilecompany.complaint.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mobilecompany.complaint.model.entity.ComplaintEntity;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ComplaintMapper extends BaseMapper<ComplaintEntity> {
}
