package com.example.prestamo.controller;

import com.example.prestamo.entity.User;
import com.example.prestamo.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Registrar un usuario con rol por defecto (ROLE_USER)
    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return userService.registerUser(user, "ROLE_USER");
    }

    // Registrar un usuario administrador (ROLE_ADMIN)
    @PostMapping("/register-admin")
    public User registerAdmin(@RequestBody User user) {
        return userService.registerUser(user, "ROLE_ADMIN");
    }

    // Listar todos los usuarios (sólo para pruebas iniciales)
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
}
