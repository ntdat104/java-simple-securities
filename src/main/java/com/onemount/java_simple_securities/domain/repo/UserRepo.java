package com.onemount.java_simple_securities.domain.repo;

import com.onemount.java_simple_securities.domain.model.User;

import java.util.Optional;

public interface UserRepo extends BaseRepo<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByPhoneNumber(String phoneNumber);
}
