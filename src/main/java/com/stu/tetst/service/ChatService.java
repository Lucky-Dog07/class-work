package com.stu.tetst.service;

import com.stu.tetst.dto.ChatRequestDTO;
import com.stu.tetst.vo.ChatResponseVO;

public interface ChatService {
    ChatResponseVO chat(ChatRequestDTO requestDTO);
}
