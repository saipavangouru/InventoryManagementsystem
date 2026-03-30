package com.inventory.dao;

import com.inventory.model.User;

public interface UserDAO {
    User login(String username, String password);
    void register(User user);
   
}