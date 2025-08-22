package com.example.work3.dto;

import com.example.work3.entity.Department;
import com.example.work3.entity.Manager;
import lombok.Data;

/**
 * @version 1.0
 * @description: TODO
 * @author: 12041
 * @date: 2025/8/21 17:23
 */
@Data
public class ManagerWithDepartmentDTO {
    private Manager manager;
    private Department department;
}