package com.mobilecompany.auth.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mobilecompany.auth.model.entity.UserEntity;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<UserEntity> {
}
