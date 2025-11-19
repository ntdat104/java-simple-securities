package com.onemount.java_simple_securities.application.service;

import com.onemount.java_simple_securities.domain.model.User;

import java.util.List;

public interface UserService {
    User createUser(User user);
    List<User> getAllUsers();
    User getUserByEmail(String email);
}
