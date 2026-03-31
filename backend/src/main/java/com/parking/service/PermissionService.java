package com.parking.service;

import com.parking.dto.RoleDTO;
import com.parking.dto.MenuDTO;
import com.parking.dto.RoleMenuDTO;
import com.parking.vo.ResultVO;

public interface PermissionService {
    ResultVO<?> createRole(RoleDTO roleDTO);
    ResultVO<?> createMenu(MenuDTO menuDTO);
    ResultVO<?> assignMenuToRole(RoleMenuDTO roleMenuDTO);
    ResultVO<?> getUserPermissions(Long userId);
}
