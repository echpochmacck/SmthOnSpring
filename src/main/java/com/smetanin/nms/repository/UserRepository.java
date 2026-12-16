package com.smetanin.nms.repository;


import com.smetanin.nms.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    public Optional<User> findById(int id);
    public User findByLogin(String login);
    public List<User> findAll();

    public User save(User user);

    public void deleteUser(int it);


}
