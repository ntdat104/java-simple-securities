package com.onemount.java_simple_securities.application.service;

import com.onemount.java_simple_securities.application.service.impl.UserServiceImpl;
import com.onemount.java_simple_securities.domain.model.User;
import com.onemount.java_simple_securities.domain.repo.UserRepo;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class UserServiceUnitTest {
    private final UserRepo userRepo = mock(UserRepo.class);
    private final UserService userService = new UserServiceImpl(userRepo);

    @Test
    void testCreateUser() {
        User user = new User().setEmail("alice@example.com").setFullName("Alice");
        when(userRepo.save(any(User.class))).thenReturn(user);
        User result = userService.createUser(user);
        assertEquals("Alice", result.getFullName());
        verify(userRepo, times(1)).save(user);
    }

    @Test
    void testGetAllUsers() {
        List<User> users = List.of(new User().setFullName("Bob"));
        when(userRepo.findAll()).thenReturn(users);
        List<User> result = userService.getAllUsers();
        assertEquals(1, result.size());
        assertEquals("Bob", result.getFirst().getFullName());
    }

    @Test
    void testGetUserByEmail() {
        User user = new User().setEmail("bob@example.com");
        when(userRepo.findByEmail("bob@example.com")).thenReturn(Optional.of(user));
        User result = userService.getUserByEmail("bob@example.com");
        assertEquals("bob@example.com", result.getEmail());
    }
}
