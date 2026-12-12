package com.smetanin.nms.service;

import com.smetanin.nms.dto.UserDto;
import com.smetanin.nms.entity.User;
import com.smetanin.nms.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDto findById(int id) {
        User user = userRepository.findById(id);
        return new UserDto(user.getId(), user.getLogin()
                , user.getEmail(),
                user.getFirst_name(),
                user.getLast_name(),
                user.getRole().getName(),
                user.isEnabled());
    }

    @Override
    public UserDto findByLogin(String login) {
        User user = userRepository.findByLogin(login);
        return new UserDto(user.getId(), user.getLogin()
                , user.getEmail(),
                user.getFirst_name(),
                user.getLast_name(),
                user.getRole().getName(),
                user.isEnabled()
        );
    }

    @Override
    public List<UserDto> getAllUsers() {
        return List.of();
    }
}
