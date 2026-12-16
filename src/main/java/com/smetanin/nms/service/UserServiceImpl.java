package com.smetanin.nms.service;

import com.smetanin.nms.dto.UserCreateDto;
import com.smetanin.nms.dto.UserDto;
import com.smetanin.nms.entity.Role;
import com.smetanin.nms.entity.User;
import com.smetanin.nms.exception.NotFoundException;
import com.smetanin.nms.repository.RoleRepository;
import com.smetanin.nms.repository.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public UserDto findById(int id) {
        User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User with id = " + id + "wasn't found"));
        return new UserDto(user.getId(), user.getLogin()
                , user.getEmail(),
                user.getFirst_name(),
                user.getLast_name(),
                user.getRole().getName(),
                user.isEnabled());
    }

    @Override
    @Transactional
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
    @Transactional
    public List<UserDto> findAll() {
        return userRepository.findAll().stream().map(user -> new UserDto(
                user.getId(),
                user.getLogin(),
                user.getEmail(),
                user.getFirst_name(),
                user.getLast_name(),
                user.getRole().getName(),
                user.isEnabled()
        )).toList();
    }

    @Override
    @Transactional
    public UserDto createUser(UserCreateDto dto) {
        User user = new User();
        user.setPassword(passwordEncoder.encode(dto.password()));
        user.setEmail(dto.email());
        user.setFirst_name(dto.first_name());
        user.setLast_name(dto.last_name());
        user.setLogin(dto.login());
        Role role = roleRepository.findById(dto.role().id());
        user.setRole(role);
        User created = userRepository.save(user);
        return new UserDto(
                created.getId(),
                created.getLogin(),
                created.getEmail(),
                created.getFirst_name(),
                created.getLast_name(),
                created.getRole().getName(),
                created.isEnabled()
        );
    }

    @Override
    @Transactional
    public UserDto updateUser(UserCreateDto dto, int id) {
        User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User with id = " + id + "wasn't found"));
        BeanUtils.copyProperties(dto, user, "role", "password");
        Role role = roleRepository.findById(dto.role().id());
        user.setRole(role);
        user = userRepository.save(user);

        return new UserDto(
                user.getId(),
                user.getLogin(),
                user.getEmail(),
                user.getFirst_name(),
                user.getLast_name(),
                user.getRole().getName(),
                user.isEnabled()
        );

    }

    @Override
    @Transactional
    public void delete(int id) {
        userRepository.deleteUser(id);
    }


}
