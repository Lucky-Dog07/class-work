package com.stu.tetst.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.stu.tetst.common.Result;
import com.stu.tetst.common.ResultCode;
import com.stu.tetst.dto.UserDTO;
import com.stu.tetst.entity.User;
import com.stu.tetst.mapper.UserMapper;
import com.stu.tetst.security.TokenStore;
import com.stu.tetst.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final TokenStore tokenStore;

    public UserServiceImpl(UserMapper userMapper, TokenStore tokenStore) {
        this.userMapper = userMapper;
        this.tokenStore = tokenStore;
    }

    @Override
    public Result<String> register(UserDTO userDTO) {
        if (!isValidUserDTO(userDTO)) {
            return Result.error(ResultCode.PARAM_INVALID);
        }

        User existingUser = findByUsername(userDTO.getUsername());
        if (existingUser != null) {
            return Result.error(ResultCode.USER_HAS_EXISTED);
        }

        User user = new User();
        user.setUsername(userDTO.getUsername().trim());
        user.setPassword(userDTO.getPassword().trim());
        userMapper.insert(user);
        return Result.success("注册成功");
    }

    @Override
    public Result<String> login(UserDTO userDTO) {
        if (!isValidUserDTO(userDTO)) {
            return Result.error(ResultCode.PARAM_INVALID);
        }

        User user = findByUsername(userDTO.getUsername());
        if (user == null) {
            return Result.error(ResultCode.USER_NOT_EXIST);
        }
        if (!user.getPassword().equals(userDTO.getPassword().trim())) {
            return Result.error(ResultCode.PASSWORD_ERROR);
        }

        String token = "Bearer " + UUID.randomUUID().toString().replace("-", "");
        tokenStore.store(token, user.getUsername());
        return Result.success(token);
    }

    @Override
    public Result<String> getUserById(Long id) {
        User user = userMapper.selectById(id);
        if (user == null) {
            return Result.error(ResultCode.USER_NOT_EXIST);
        }
        return Result.success("查询成功，用户ID=" + user.getId() + "，用户名=" + user.getUsername());
    }

    private User findByUsername(String username) {
        return userMapper.selectOne(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, username.trim()));
    }

    private boolean isValidUserDTO(UserDTO userDTO) {
        return userDTO != null
                && StringUtils.hasText(userDTO.getUsername())
                && StringUtils.hasText(userDTO.getPassword());
    }
}
