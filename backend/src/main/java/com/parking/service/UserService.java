package com.parking.service;

import com.parking.dto.UserDTO;
import com.parking.dto.UserLoginDTO;
import com.parking.vo.ResultVO;
import com.parking.vo.UserVO;

public interface UserService {
    ResultVO<?> register(UserDTO userDTO);
    ResultVO<?> login(UserLoginDTO loginDTO);
    ResultVO<UserVO> getUserInfo(Long userId);
    ResultVO<?> updateUserInfo(Long userId, UserDTO userDTO);
    ResultVO<?> disableUser(Long userId);
}
