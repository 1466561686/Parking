package com.parking.controller;

import com.parking.dto.UserDTO;
import com.parking.dto.UserLoginDTO;
import com.parking.service.UserService;
import com.parking.vo.ResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResultVO<?> register(@RequestBody UserDTO userDTO) {
        return userService.register(userDTO);
    }

    @PostMapping("/login")
    public ResultVO<?> login(@RequestBody UserLoginDTO loginDTO) {
        return userService.login(loginDTO);
    }

    @GetMapping("/info")
    public ResultVO<?> getUserInfo(@RequestAttribute("userId") Long userId) {
        return userService.getUserInfo(userId);
    }

    @PutMapping("/profile")
    public ResultVO<?> updateUserInfo(@RequestAttribute("userId") Long userId, @RequestBody UserDTO userDTO) {
        return userService.updateUserInfo(userId, userDTO);
    }

    @PutMapping("/disable/{id}")
    public ResultVO<?> disableUser(@PathVariable Long id) {
        return userService.disableUser(id);
    }
}
