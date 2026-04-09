package com.stu.tetst.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.stu.tetst.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
