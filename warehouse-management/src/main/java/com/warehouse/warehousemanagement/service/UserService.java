package com.warehouse.warehousemanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.warehouse.warehousemanagement.dto.LoginRequest;
import com.warehouse.warehousemanagement.dto.UserRequest;
import com.warehouse.warehousemanagement.entity.Role;
import com.warehouse.warehousemanagement.entity.User;
import com.warehouse.warehousemanagement.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    private static final String MANAGER_ACCESS_CODE = "WHM2026@Admin";

    public String registerUser(UserRequest request) {

        // Email Already Exists
        if (userRepository.findByEmail(request.getEmail()) != null) {
            return "Email already registered.";
        }

        // Manager Validation
        if (request.getRole() == Role.MANAGER) {

            if (request.getManagerCode() == null
                    || !MANAGER_ACCESS_CODE.equals(request.getManagerCode())) {

                return "Invalid Manager Access Code";
            }
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());

        userRepository.save(user);

        return "Registration Successful";
    }

    public List<User> getAllUsers() {

        return userRepository.findAll();

    }

    public User getUserById(Long id) {

        return userRepository.findById(id).orElse(null);

    }

    public ResponseEntity<String> loginUser(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail());

        if (user == null) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Email not found");

        }

        if (!user.getPassword().equals(request.getPassword())) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid Password");

        }

        return ResponseEntity.ok("Login Successful");

    }

}