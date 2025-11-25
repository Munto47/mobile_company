package com.mobilecompany.notification.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mobilecompany.notification.model.entity.NotificationLogEntity;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface NotificationLogMapper extends BaseMapper<NotificationLogEntity> {
}
