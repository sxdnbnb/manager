package com.example.work3.service.impl;


import com.example.work3.dto.*;
import com.example.work3.entity.Department;
import com.example.work3.entity.Manager;
import com.example.work3.mapper.DepartmentMapper;
import com.example.work3.mapper.ManagerMapper;
import com.example.work3.service.ManagerService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @version 1.0
 * @description: 服务实现类
 * @author: 12041
 * @date: 2025/8/20 12:24
 */
@Service
public class ManagerServiceImpl implements ManagerService {
    @Autowired
    private ManagerMapper managerMapper;
    @Autowired
    private DepartmentMapper departmentMapper;

    // 接口一
    @Override
    public PageResult<Manager> queryManagers(ManagerRequestDTO dto) {
        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());
        List<Manager> list = managerMapper.queryManagers(dto);
        PageInfo<Manager> pageInfo = new PageInfo<>(list);
        return PageResult.of(pageInfo);
    }

    // 接口二
    @Override
    public PageResult<Manager> queryByDepartments(ManagerRequestDTO dto) {
        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());
        List<Manager> list = managerMapper.queryManagersByDepartments(dto);
        PageInfo<Manager> pageInfo = new PageInfo<>(list);
        return PageResult.of(pageInfo);
    }

    // 接口三
    @Override
    public Result updateManager(ManagerRequestDTO dto) {
        // 参数校验
        if (dto.getManagerNo() == null || dto.getManagerNo().isEmpty()) {
            return Result.fail("工号不能为空");
        }

        int rows = managerMapper.updateManager(dto);
        if (rows > 0) {
            return Result.ok("更新成功");
        } else {
            return Result.fail("未找到该员工或没有需要更新的字段");
        }
    }

    // 接口四
    @Override
    public Result deleteManager(String managerNo) {
        if (managerNo == null || managerNo.isEmpty()) {
            return Result.fail("工号不能为空");
        }

        int rows = managerMapper.deleteManager(managerNo);
        if (rows > 0) {
            return Result.ok("删除成功");
        } else {
            return Result.fail("未找到该员工");
        }
    }

    @Override
    public Result addManager(Manager manager) {
        if (manager.getManagerNo() == null || manager.getManagerNo().isEmpty()) {
            return Result.fail("工号不能为空");
        }
        if (manager.getManagerName() == null || manager.getManagerName().isEmpty()) {
            return Result.fail("姓名不能为空");
        }

        int rows = managerMapper.insertManager(manager);
        if (rows > 0) {
            return Result.ok("新增成功");
        } else {
            return Result.fail("新增失败");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class) // 开启事务回滚
    public void addManagerWithDepartment(Manager manager, Department department) {
        // 1. 插入部门
        departmentMapper.insertDepartment(department);

        // 2. 模拟异常
        if (manager.getManagerNo() == null) {
            throw new RuntimeException("Manager 编号不能为空！");
        }

        // 3. 插入员工
        managerMapper.insertManager(manager);
    }

}
