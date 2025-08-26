package com.example.work3.controller;

import com.example.work3.dto.*;
import com.example.work3.entity.Department;
import com.example.work3.entity.Manager;
import com.example.work3.feign.DepartFeignClient;
import com.example.work3.service.ManagerService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

/**
 * @version 1.0
 * @description: TODO
 * @author: 12041
 * @date: 2025/8/20 13:54
 */
@Slf4j
@RestController
@RequestMapping("/managers")
public class ManagerController {
    @Autowired
    private ManagerService managerService;

    @Autowired
    private DepartFeignClient departFeignClient;

    // 接口1
    @PostMapping("/query")
    public Result queryManagers(@RequestBody ManagerRequestDTO dto) {
        PageResult<Manager> pageResult = managerService.queryManagers(dto);
        return Result.ok(pageResult);
    }

    // 接口2
    @PostMapping("/queryByDepartments")
    public Result queryManagersByDepartments(@RequestBody ManagerRequestDTO dto) {
        PageResult<Manager> pageResult = managerService.queryByDepartments(dto);
        System.out.println(pageResult);
        Result department = departFeignClient.queryDepartById(dto.getDepartmentId());
        System.out.println(department.getData());
        return Result.ok(pageResult);
    }

    // 接口3
    @PutMapping("/update")
    public Result updateManager(@RequestBody ManagerRequestDTO dto) {
        return managerService.updateManager(dto);
    }

    // 接口4
    @DeleteMapping("/{managerNo}")
    public Result deleteManager(@PathVariable String managerNo) {
        return managerService.deleteManager(managerNo);
    }

    // 接口5
    @PostMapping("/add")
    public Result addManager(@RequestBody Manager manager) {
        System.out.println("插入前ID: " + manager.getManagerId());
        Result result = managerService.addManager(manager);
        System.out.println("插入后ID: " + manager.getManagerId());
        return result;
    }

    // 插入员工同时插入部门
    @PostMapping("/addWithDepartment")
    public Result addWithDepartment(@RequestBody ManagerWithDepartmentDTO dto) {
        try {
            managerService.addManagerWithDepartment(dto.getManager(), dto.getDepartment());
            return Result.ok("添加成功");
        } catch (Exception e) {
            log.error("添加员工及部门失败，事务已回滚", e);
            return Result.fail("添加失败：" + e.getMessage());
        }
    }

}

