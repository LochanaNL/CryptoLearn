package com.cryptolearn.controller;

import com.cryptolearn.entity.User;
import com.cryptolearn.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.cryptolearn.dto.UserRequestDTO;
import com.cryptolearn.dto.LoginRequestDTO;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    @Autowired
    private UserService userService;

    // Create new user
   @PostMapping("/register")
    public User registerUser(@RequestBody UserRequestDTO request) {
    return userService.registerUser(request);
    }

    @PostMapping("/login")
    public User loginUser(
        @RequestBody LoginRequestDTO request) {

    return userService.loginUser(request);
}
    
}