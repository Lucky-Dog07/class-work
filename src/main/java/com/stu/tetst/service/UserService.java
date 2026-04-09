package com.stu.tetst.service;

import com.stu.tetst.common.Result;
import com.stu.tetst.dto.UserDTO;

public interface UserService {

    Result<String> register(UserDTO userDTO);

    Result<String> login(UserDTO userDTO);

    Result<String> getUserById(Long id);
}
