package com.heart.dto;

import lombok.Data;

@Data
public class PageInfoDTO {


    /**
     * 分页信息DTO
     */

    private int currentPage; // 当前页码
    private int pageSize;    // 每页条数
    private int totalRows;   // 总记录数
    private int totalPages;  // 总页数
    private String path;     // 请求路径（前端拼接分页URL用）

}
