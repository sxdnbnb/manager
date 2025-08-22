package com.example.work3.service;

import com.example.work3.dto.*;
import com.example.work3.entity.Department;
import com.example.work3.entity.Manager;
import com.github.pagehelper.PageInfo;

import java.util.List;


/**
 * @version 1.0
 * @description: 功能接口
 * @author: 12041
 * @date: 2025/8/20 11:18
 */
public interface ManagerService {
    // a.接口一:支持按照姓名(模糊査询)、工号、机构id、机构名称(模糊查询)、状态查
    // 询员工信息(以上四个条件可以输入一个也可以输入多个)，结果支持分页展示
    PageResult<Manager> queryManagers(ManagerRequestDTO dto);

    // b.接口二:支持输入机构列表，查询多个机构下的员工信息，结果支持分页展示
    PageResult<Manager> queryByDepartments(ManagerRequestDTO dto);

    // c.接口三:更新指定员工的状态值、机构号、机构名称(以上三个信息可以输入一个也可
    // 以输入多个)
    Result updateManager(ManagerRequestDTO dto);

    // d.接口四:指定工号删除员工
    Result deleteManager(String managerNo);

    // e.接口五:新增员工信息
    Result addManager(Manager manager);

    // 同时插入部门和员工
    void addManagerWithDepartment(Manager manager, Department department);
}
