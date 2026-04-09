package com.stu.tetst.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.stu.tetst.common.Result;
import com.stu.tetst.common.ResultCode;
import com.stu.tetst.security.TokenStore;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final TokenStore tokenStore;

    public AuthInterceptor(TokenStore tokenStore) {
        this.tokenStore = tokenStore;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String method = request.getMethod();
        String uri = request.getRequestURI();

        boolean isRegister = "POST".equalsIgnoreCase(method) && "/api/users".equals(uri);
        boolean isLogin = "POST".equalsIgnoreCase(method) && "/api/users/login".equals(uri);
        if (isRegister || isLogin) {
            return true;
        }

        String token = request.getHeader("Authorization");
        if (token == null || token.isBlank() || !tokenStore.isValid(token)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write(objectMapper.writeValueAsString(
                    Result.error(ResultCode.TOKEN_INVALID)
            ));
            return false;
        }

        return true;
    }
}
