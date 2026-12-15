package com.smetanin.nms.repository;


import com.smetanin.nms.entity.User;

import java.util.List;

public interface UserRepository {
    public User findById(int id);
    public User findByLogin(String login);
    public List<User> findAll();

    public User save(User user);


}
