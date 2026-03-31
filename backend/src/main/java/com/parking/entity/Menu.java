package com.parking.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.util.Date;

@Data
@TableName("sys_menu")
public class Menu {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    @TableField("menu_name")
    private String menuName;
    
    @TableField("path")
    private String path;
    
    @TableField("icon")
    private String icon;
    
    @TableField("parent_id")
    private Long parentId;
    
    @TableField("sort")
    private Integer sort;
    
    @TableField("is_show")
    private Integer isShow;
    
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;
    
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;
}
