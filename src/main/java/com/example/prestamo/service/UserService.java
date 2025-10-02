package com.example.prestamo.service;

import com.example.prestamo.entity.User;

import java.util.Optional;
import java.util.List;

public interface UserService {
    User registerUser(User user, String roleName);
    Optional<User> findByEmail(String email);
    List<User> getAllUsers();
}

