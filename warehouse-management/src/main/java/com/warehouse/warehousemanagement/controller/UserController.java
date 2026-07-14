package com.warehouse.warehousemanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.warehouse.warehousemanagement.dto.LoginRequest;
import com.warehouse.warehousemanagement.dto.UserRequest;
import com.warehouse.warehousemanagement.entity.User;
import com.warehouse.warehousemanagement.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
public ResponseEntity<String> registerUser(@Valid @RequestBody UserRequest request) {

    String response = userService.registerUser(request);

    if(response.equals("Registration Successful")){

        return ResponseEntity.ok(response);

    }

    return ResponseEntity.badRequest().body(response);

}

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {

        return userService.loginUser(request);

    }

    @GetMapping
    public List<User> getAllUsers() {

        return userService.getAllUsers();

    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {

        return userService.getUserById(id);

    }

}