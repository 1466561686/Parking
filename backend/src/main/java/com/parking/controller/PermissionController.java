package com.parking.controller;

import com.parking.dto.RoleDTO;
import com.parking.dto.MenuDTO;
import com.parking.dto.RoleMenuDTO;
import com.parking.service.PermissionService;
import com.parking.vo.ResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/permission")
public class PermissionController {

    @Autowired
    private PermissionService permissionService;

    @PostMapping("/role")
    public ResultVO<?> createRole(@RequestBody RoleDTO roleDTO) {
        return permissionService.createRole(roleDTO);
    }

    @PostMapping("/menu")
    public ResultVO<?> createMenu(@RequestBody MenuDTO menuDTO) {
        return permissionService.createMenu(menuDTO);
    }

    @PostMapping("/role-menu")
    public ResultVO<?> assignMenuToRole(@RequestBody RoleMenuDTO roleMenuDTO) {
        return permissionService.assignMenuToRole(roleMenuDTO);
    }

    @GetMapping("/user-perms/{userId}")
    public ResultVO<?> getUserPermissions(@PathVariable Long userId) {
        return permissionService.getUserPermissions(userId);
    }
}
