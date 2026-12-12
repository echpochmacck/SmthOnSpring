package com.smetanin.nms.service;

import com.smetanin.nms.dto.UserDto;
import com.smetanin.nms.entity.User;

import java.util.List;

public interface UserService {
    public UserDto findById(int id);
    public UserDto findByLogin(String login);
    public List<UserDto> getAllUsers();
}
