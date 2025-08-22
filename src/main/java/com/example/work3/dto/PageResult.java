package com.example.work3.dto;

import com.github.pagehelper.PageInfo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @version 1.0
 * @description: TODO
 * @author: 12041
 * @date: 2025/8/21 10:12
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResult<T> {
    private List<T> list;  // 数据列表
    private long total;     // 总记录数
    private int pageNum;    // 当前页码
    private int pageSize;   // 每页大小

    // 静态工厂方法，方便从 PageInfo 创建 PageResult
    public static <T> PageResult<T> of(PageInfo<T> pageInfo) {
        return new PageResult<>(
                pageInfo.getList(),
                pageInfo.getTotal(),
                pageInfo.getPageNum(),
                pageInfo.getPageSize()
        );
    }
}