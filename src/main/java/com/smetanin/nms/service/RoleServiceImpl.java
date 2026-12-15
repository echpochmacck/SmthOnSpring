package com.smetanin.nms.service;

import com.smetanin.nms.dto.RoleCreateDto;
import com.smetanin.nms.dto.RoleDto;
import com.smetanin.nms.entity.Role;
import com.smetanin.nms.repository.RoleRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepository roleRepository;


    @Override
    @Transactional
    public RoleDto findById(int id) {
        Role role = roleRepository.findById(id);
        return new RoleDto(role.getId(), role.getName());
    }

    @Override
    @Transactional
    public RoleDto createRole(RoleCreateDto dto) {
        Role role = new Role();
        role.setName(dto.getName());
        role = roleRepository.createRole(role);
        return new RoleDto(role.getId(), role.getName());
    }

    @Override
    @Transactional
    public List<RoleDto> findAll() {
        return roleRepository.findAll().stream().map(role -> new RoleDto(
                role.getId(),
                role.getName()
        )).toList();
    }
}
