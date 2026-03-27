package com.stu.tetst.controller;

import com.stu.tetst.common.Result;
import com.stu.tetst.entity.User;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/{id}")
    public Result<String> getUser(@PathVariable("id") Long id) {
        String data = "正在返回 ID 为 " + id + " 的用户信息";
        return Result.success("查询成功", data);
    }

    @PostMapping
    public Result<String> createUser(@RequestBody User user) {
        String data = "接收到用户：" + user.getName() + "，年龄：" + user.getAge();
        return Result.success("新增成功", data);
    }

    @PutMapping("/{id}")
    public Result<String> updateUser(@PathVariable("id") Long id, @RequestBody User user) {
        String data = "ID " + id + " 的用户已修改为：" + user.getName();
        return Result.success("更新成功", data);
    }

    @DeleteMapping("/{id}")
    public Result<String> deleteUser(@PathVariable("id") Long id) {
        String data = "已移除 ID 为 " + id + " 的用户";
        return Result.success("删除成功", data);
    }

    @GetMapping("/error")
    public Result<String> triggerError() {
        int value = 1 / 0;
        return Result.success("异常测试成功", String.valueOf(value));
    }
}

