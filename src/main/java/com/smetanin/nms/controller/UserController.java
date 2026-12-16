package com.smetanin.nms.controller;

import com.smetanin.nms.dto.ApiResponse;
import com.smetanin.nms.dto.UserCreateDto;
import com.smetanin.nms.dto.UserDto;
import com.smetanin.nms.helpers.ApiResponseBuilder;
import com.smetanin.nms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/users/{id}")
    private ResponseEntity<ApiResponse<UserDto>> getUser(@PathVariable("id") int id) {
        return ApiResponseBuilder.ok(userService.findById(id));
    }

    @GetMapping("/users")
    private ResponseEntity<ApiResponse<List<UserDto>>> getAllUsers() {
        return ApiResponseBuilder.ok(userService.findAll());
    }

    @PostMapping("/users")
    private ResponseEntity<ApiResponse<UserDto>> createUser(@RequestBody UserCreateDto dto) {
        return ApiResponseBuilder.ok(userService.createUser(dto));
    }

    @PatchMapping("/users/{id}")
    private ResponseEntity<ApiResponse<UserDto>> updateUser(@RequestBody UserCreateDto dto,
                                                            @PathVariable("id") int id) {
        return ApiResponseBuilder.ok(userService.updateUser(dto, id));
    }

    @DeleteMapping("/users/{id}")
    private ResponseEntity<Void> deleteUser(@PathVariable("id") int id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
