package com.example.work3.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @version 1.0
 * @description: 实体类
 * @author: 12041
 * @date: 2025/8/20 10:57
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Manager {
    int managerId; // 自增主键
    String  managerNo; // 工号
    String  managerName; // 姓名
    String  departmentId; // 机构号
    String  departmentName; // 机构名称
    String  status; // 状态 0-正常 1-异常
}
