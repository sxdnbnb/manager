package com.example.work3.mapper;

import com.example.work3.entity.Department;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DepartmentMapper {
    int insertDepartment(Department department);
}
