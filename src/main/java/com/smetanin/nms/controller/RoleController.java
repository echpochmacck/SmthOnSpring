package com.smetanin.nms.controller;

import com.smetanin.nms.dto.ApiResponse;
import com.smetanin.nms.dto.RoleCreateDto;
import com.smetanin.nms.dto.RoleDto;
import com.smetanin.nms.entity.Role;
import com.smetanin.nms.helpers.ApiResponseBuilder;
import com.smetanin.nms.service.RoleService;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RoleController {
    @Autowired
    private RoleService roleService;

    @PostMapping("/roles")
    public ResponseEntity<ApiResponse<RoleDto>> createRole(@RequestBody RoleCreateDto dto, HttpServletRequest request, HttpServletResponse response) {
        response.setStatus(HttpServletResponse.SC_CREATED);
        RoleDto res = roleService.createRole(dto);
        return ApiResponseBuilder.ok(res);
    }

    @GetMapping("/roles")
    public ResponseEntity<ApiResponse<List<RoleDto>>> getAllRoles() {
        return ApiResponseBuilder.ok(roleService.findAll());
    }
}
