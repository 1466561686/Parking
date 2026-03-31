package com.parking.dto;

import lombok.Data;

@Data
public class MenuDTO {
    private String menuName;
    private String path;
    private String icon;
    private Long parentId;
}
