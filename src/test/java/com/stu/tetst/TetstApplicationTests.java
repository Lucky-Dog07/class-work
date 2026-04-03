package com.stu.tetst;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest
class TetstApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void createUserWithoutTokenShouldPass() throws Exception {
        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name":"Tom",
                                  "age":20
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void getUserWithoutTokenShouldPass() throws Exception {
        mockMvc.perform(get("/api/users/1001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void loginWithoutTokenShouldPass() throws Exception {
        mockMvc.perform(post("/api/users/login"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data").value("mock-token"));
    }

    @Test
    void deleteUserWithoutTokenShouldBeBlocked() throws Exception {
        mockMvc.perform(delete("/api/users/1001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(401))
                .andExpect(jsonPath("$.msg").value("非法操作，敏感动作 [DELETE /api/users/1001] 需要 Token 认证"));
    }

    @Test
    void putUserWithTokenShouldPass() throws Exception {
        mockMvc.perform(put("/api/users/1001")
                        .header("Authorization", "mock-token")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name":"Jerry",
                                  "age":21
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

}
