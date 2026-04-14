package com.stu.tetst.security;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class TokenStore {

    private final Map<String, String> tokens = new ConcurrentHashMap<>();

    public void store(String token, String username) {
        tokens.put(token, username);
    }

    public boolean isValid(String token) {
        return tokens.containsKey(token);
    }
}
