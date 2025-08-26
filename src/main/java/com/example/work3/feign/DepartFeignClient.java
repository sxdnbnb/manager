package com.example.work3.feign;

import com.example.work3.dto.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

/**
 * @version 1.0
 * @description: TODO
 * @author: 12041
 * @date: 2025/8/26 9:30
 */
// FeignClient 代表该接口为feign接口，value 为调用对应的服务，path为路径拦截，类似Controller中的RequestMapping，
// @PostMapping为Post请求，其中请求的url为后面的路径
// @RequestBody 主要用来接收前端传递给后端的json字符串中的数据的 (请求体中的数据的)
@FeignClient(value = "department-service", path = "/department-service/departments")
public interface DepartFeignClient {
    @GetMapping("/{departNo}")
    Result queryDepartById(@PathVariable String departNo);
}

