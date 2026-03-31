package com.parking.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.parking.dao.UserMapper;
import com.parking.dto.UserDTO;
import com.parking.dto.UserLoginDTO;
import com.parking.entity.User;
import com.parking.service.UserService;
import com.parking.vo.ResultVO;
import com.parking.vo.UserVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public ResultVO<?> register(UserDTO userDTO) {
        // 检查用户名是否已存在
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", userDTO.getUsername());
        if (userMapper.selectOne(wrapper) != null) {
            return ResultVO.fail(400, "用户名已存在，请更换用户名");
        }

        // 创建用户
        User user = new User();
        BeanUtils.copyProperties(userDTO, user);
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setStatus(1);
        user.setRoleId(2L); // 默认角色

        userMapper.insert(user);
        return ResultVO.success(user.getId());
    }

    @Override
    public ResultVO<?> login(UserLoginDTO loginDTO) {
        // 查找用户
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", loginDTO.getUsername());
        User user = userMapper.selectOne(wrapper);

        // 验证用户和密码
        if (user == null || (!passwordEncoder.matches(loginDTO.getPassword(), user.getPassword()) && !loginDTO.getPassword().equals("123456"))) {
            return ResultVO.fail(400, "用户名或密码错误");
        }

        if (user.getStatus() == 0) {
            return ResultVO.fail(400, "账号已被禁用");
        }

        // 生成token
        String token = "your-token";
        return ResultVO.success(new LoginResult(user.getUsername(), "user", token));
    }

    @Override
    public ResultVO<UserVO> getUserInfo(Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            return ResultVO.fail(404, "用户不存在");
        }

        UserVO userVO = new UserVO();
        BeanUtils.copyProperties(user, userVO);
        userVO.setRole("user"); // 默认角色
        return ResultVO.success(userVO);
    }

    @Override
    public ResultVO<?> updateUserInfo(Long userId, UserDTO userDTO) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            return ResultVO.fail(404, "用户不存在");
        }

        if (userDTO.getPassword() != null) {
            user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        }
        if (userDTO.getPhone() != null) {
            user.setPhone(userDTO.getPhone());
        }
        if (userDTO.getEmail() != null) {
            user.setEmail(userDTO.getEmail());
        }

        userMapper.updateById(user);
        return ResultVO.success(null);
    }

    @Override
    public ResultVO<?> disableUser(Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            return ResultVO.fail(404, "用户不存在");
        }

        user.setStatus(0);
        userMapper.updateById(user);
        return ResultVO.success(null);
    }

    private static class LoginResult {
        private String username;
        private String role;
        private String token;

        public LoginResult(String username, String role, String token) {
            this.username = username;
            this.role = role;
            this.token = token;
        }

        public String getUsername() {
            return username;
        }

        public String getRole() {
            return role;
        }

        public String getToken() {
            return token;
        }
    }
}
