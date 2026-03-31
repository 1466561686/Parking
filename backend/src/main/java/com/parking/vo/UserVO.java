package com.parking.vo;

import lombok.Data;

@Data
public class UserVO {
    private Long id;
    private String username;
    private String phone;
    private String email;
    private String role;
    private Integer status;
}
