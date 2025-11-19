package com.onemount.java_simple_securities.application.service;

import com.onemount.java_simple_securities.domain.model.User;
import com.onemount.java_simple_securities.domain.repo.UserRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest // @DataJpaTest tự động dùng H2 in-memory, nhanh và sạch.
public class UserServiceIntegrationTest {
    @Autowired
    private UserRepo userRepo;

    @Test
    void testSaveAndFind() {
        User user = new User()
                .setFullName("Charlie")
                .setEmail("charlie@example.com")
                .setPhoneNumber("1234567890")
                .setPasswordHash("123456");
        userRepo.save(user);

        assertEquals("Charlie", userRepo.findByEmail(user.getEmail()).get().getFullName());
    }
}
