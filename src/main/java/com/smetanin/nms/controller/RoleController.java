package com.smetanin.nms.controller;

import com.smetanin.nms.dto.RoleCreateDto;
import com.smetanin.nms.dto.RoleDto;
import com.smetanin.nms.entity.Role;
import com.smetanin.nms.service.RoleService;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RoleController {
    @Autowired
    private RoleService roleService;

    @PostMapping("/roles")
    public RoleDto createRole(@RequestBody RoleCreateDto dto, HttpServletRequest request, HttpServletResponse response) {
        response.setStatus(HttpServletResponse.SC_CREATED);
        RoleDto res = roleService.createRole(dto);
        return res;
    }
}
