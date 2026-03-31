package com.parking.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.util.Date;

@Data
@TableName("sys_role_menu")
public class RoleMenu {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    @TableField("role_id")
    private Long roleId;
    
    @TableField("menu_id")
    private Long menuId;
    
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;
}
