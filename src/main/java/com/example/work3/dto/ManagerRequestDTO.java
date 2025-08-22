package com.example.work3.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ManagerRequestDTO {
    // 公共字段
    private String managerNo;            // 工号
    private String managerName;          // 姓名
    private List<String> departmentIds;  // 机构ID列表
    private String departmentId;         // 单机构ID
    private String departmentName;       // 机构名称
    private Integer status;              // 状态 0-正常 1-异常

    // 分页字段
    private Integer pageNum;
    private Integer pageSize;
}
