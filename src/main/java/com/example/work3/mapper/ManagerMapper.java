package com.example.work3.mapper;

import com.example.work3.dto.*;
import com.example.work3.entity.Manager;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @version 1.0
 * @description: TODO
 * @author: 12041
 * @date: 2025/8/20 11:17
 */

// 用了@MapperScan("com.example.work3.mapper")就可以不用@Mapper
@Mapper
public interface ManagerMapper {
    // 接口一: 条件分页查询
    List<Manager> queryManagers(ManagerRequestDTO dto);

    // 接口二: 按机构列表查询
    List<Manager> queryManagersByDepartments(ManagerRequestDTO dto);

    // 接口三: 更新指定员工信息
    int updateManager(ManagerRequestDTO dto);

    // 接口四: 删除员工
    int deleteManager(String managerNo);

    // 接口五: 新增员工
    int insertManager(Manager manager);
}
