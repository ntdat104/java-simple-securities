package com.onemount.java_simple_securities.domain.repo;

import com.onemount.java_simple_securities.domain.model.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends BaseRepo<User, Long> {
    User findByEmail(String email);
}
