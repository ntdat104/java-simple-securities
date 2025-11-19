package com.onemount.java_simple_securities.application.service.impl;

import com.onemount.java_simple_securities.application.service.UserService;
import com.onemount.java_simple_securities.domain.model.User;
import com.onemount.java_simple_securities.domain.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class UserServiceImpl extends BaseService implements UserService {
    private final UserRepo userRepo;

    public User createUser(User user) {
        return userRepo.save(user);
    }

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    public User getUserByEmail(String email) {
        return userRepo.findByEmail(email).orElse(null);
    }
}
