package com.smetanin.nms.service;

import com.smetanin.nms.dto.RoleCreateDto;
import com.smetanin.nms.dto.RoleDto;
import com.smetanin.nms.entity.Role;

import java.util.List;

public interface RoleService {
    public RoleDto findById(int id);
    public RoleDto createRole(RoleCreateDto role);
    public List<RoleDto> findAll();
}
