package com.smetanin.nms.repository;

import com.smetanin.nms.entity.Role;

import java.util.List;

public interface RoleRepository {
    public Role findById(int id);
    public Role createRole(Role role);
    public List<Role> findAll();
}
