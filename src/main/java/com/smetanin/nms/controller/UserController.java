package com.smetanin.nms.controller;

import com.smetanin.nms.dto.UserDto;
import com.smetanin.nms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/users/{id}")
    private UserDto getUser(@PathVariable("id") int id) {
        return userService.findById(id);
    }
}
