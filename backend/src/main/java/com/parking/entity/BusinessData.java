package com.parking.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.util.Date;

@Data
@TableName("biz_data")
public class BusinessData {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    @TableField("data_name")
    private String dataName;
    
    @TableField("data_content")
    private String dataContent;
    
    @TableField("create_user_id")
    private Long createUserId;
    
    @TableField("status")
    private Integer status;
    
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;
    
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;
}
