package com.stu.tetst;

import com.stu.tetst.common.Result;
import com.stu.tetst.config.WebConfig;
import com.stu.tetst.controller.UserController;
import com.stu.tetst.exception.GlobalExceptionHandler;
import com.stu.tetst.interceptor.AuthInterceptor;
import com.stu.tetst.mapper.UserMapper;
import com.stu.tetst.security.TokenStore;
import com.stu.tetst.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@WebMvcTest(UserController.class)
@Import({WebConfig.class, AuthInterceptor.class, TokenStore.class, GlobalExceptionHandler.class})
class TetstApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TokenStore tokenStore;

    @MockBean
    private UserService userService;

    @MockBean
    private UserMapper userMapper;

    @Test
    void registerWithoutTokenShouldPass() throws Exception {
        when(userService.register(any())).thenReturn(Result.success("注册成功"));

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "username":"Tom",
                                  "password":"123"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").value("注册成功"));
    }

    @Test
    void loginWithoutTokenShouldPass() throws Exception {
        when(userService.login(any())).thenReturn(Result.success("Bearer mock-token"));

        mockMvc.perform(post("/api/users/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "username":"Tom",
                                  "password":"123"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data").value("Bearer mock-token"));
    }

    @Test
    void getUserWithoutTokenShouldBeBlocked() throws Exception {
        mockMvc.perform(get("/api/users/1001"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.code").value(401));
    }

    @Test
    void getUserWithTokenShouldPass() throws Exception {
        String token = "Bearer mock-token";
        tokenStore.store(token, "Tom");
        when(userService.getUserById(eq(1001L))).thenReturn(Result.success("查询成功，用户ID=1001，用户名=Tom"));

        mockMvc.perform(get("/api/users/1001")
                        .header("Authorization", token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").value("查询成功，用户ID=1001，用户名=Tom"));
    }
}
