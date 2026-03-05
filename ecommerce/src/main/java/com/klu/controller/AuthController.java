package com.klu.controller;

import org.springframework.web.bind.annotation.*;

import com.klu.model.User;
import com.klu.service.UserService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService service;

    public AuthController(UserService service) {
        this.service = service;
    }

    // SIGNUP
    @PostMapping("/signup")
    public User register(@RequestBody User user) {
        return service.registerUser(user);
    }

    // LOGIN
    @PostMapping("/login")
    public User login(@RequestBody User user) {

        User existingUser = service.login(user.getEmail(), user.getPassword());

        if(existingUser != null) {
            return existingUser;
        }

        return null;
    }

}