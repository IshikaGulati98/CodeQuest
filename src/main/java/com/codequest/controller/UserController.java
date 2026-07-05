package com.codequest.controller;

import com.codequest.dto.LoginRequest;
import com.codequest.model.User;
import com.codequest.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.codequest.security.JwtService;
import com.codequest.dto.LoginResponse;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;
    private final JwtService jwtService;

    public UserController(UserService service, JwtService jwtService) {
        this.service = service;
        this.jwtService = jwtService;
    }
    @PostMapping("/register")
    public String register(@RequestBody User user) {

        if(service.register(user))
            return "Registration Successful";

        return "Email already exists";
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        User user = service.login(request);

        if (user == null) {

            return ResponseEntity
                    .badRequest()
                    .body("Invalid Email or Password");

        }

        String token = jwtService.generateToken(user);

        LoginResponse response = new LoginResponse(
                token,
                user.getUsername(),
                user.getEmail()
        );

        return ResponseEntity.ok(response);

    }


}