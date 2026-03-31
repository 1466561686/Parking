package com.parking.service.impl;

import com.parking.dao.RoleMapper;
import com.parking.dao.MenuMapper;
import com.parking.dao.RoleMenuMapper;
import com.parking.dto.RoleDTO;
import com.parking.dto.MenuDTO;
import com.parking.dto.RoleMenuDTO;
import com.parking.entity.Role;
import com.parking.entity.Menu;
import com.parking.entity.RoleMenu;
import com.parking.service.PermissionService;
import com.parking.vo.ResultVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class PermissionServiceImpl implements PermissionService {

    @Autowired
    private RoleMapper roleMapper;

    @Autowired
    private MenuMapper menuMapper;

    @Autowired
    private RoleMenuMapper roleMenuMapper;

    @Override
    public ResultVO<?> createRole(RoleDTO roleDTO) {
        Role role = new Role();
        BeanUtils.copyProperties(roleDTO, role);
        roleMapper.insert(role);
        return ResultVO.success(role.getId());
    }

    @Override
    public ResultVO<?> createMenu(MenuDTO menuDTO) {
        Menu menu = new Menu();
        BeanUtils.copyProperties(menuDTO, menu);
        menu.setSort(0);
        menu.setIsShow(1);
        menuMapper.insert(menu);
        return ResultVO.success(menu.getId());
    }

    @Override
    @Transactional
    public ResultVO<?> assignMenuToRole(RoleMenuDTO roleMenuDTO) {
        // 先删除旧的关联
        roleMenuMapper.delete(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<RoleMenu>()
                .eq("role_id", roleMenuDTO.getRoleId()));

        // 新增关联
        for (Long menuId : roleMenuDTO.getMenuIds()) {
            RoleMenu roleMenu = new RoleMenu();
            roleMenu.setRoleId(roleMenuDTO.getRoleId());
            roleMenu.setMenuId(menuId);
            roleMenuMapper.insert(roleMenu);
        }

        return ResultVO.success(null);
    }

    @Override
    public ResultVO<?> getUserPermissions(Long userId) {
        // 这里简化处理，实际应该根据用户角色获取权限
        List<Long> menuIds = new ArrayList<>();
        List<String> perms = new ArrayList<>();
        perms.add("user:list");
        perms.add("user:delete");

        return ResultVO.success(new PermissionResult(menuIds, perms));
    }

    private static class PermissionResult {
        private List<Long> menuIds;
        private List<String> perms;

        public PermissionResult(List<Long> menuIds, List<String> perms) {
            this.menuIds = menuIds;
            this.perms = perms;
        }

        public List<Long> getMenuIds() {
            return menuIds;
        }

        public List<String> getPerms() {
            return perms;
        }
    }
}
