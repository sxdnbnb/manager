package com.example.work3.client;

import com.example.work3.entity.Department;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

@FeignClient(value = "work3-service", path = "/depart")
public interface AnotherServiceClient {
    @PostMapping("/info")
    Department getDepartById(@RequestBody Map<String, Object> map);//根据id获取部门信息
}