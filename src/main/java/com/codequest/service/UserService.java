package com.codequest.service;

import com.codequest.dto.LoginRequest;
import com.codequest.model.User;
import com.codequest.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public boolean register(User user) {

        if(repository.existsByEmail(user.getEmail())){//if the user has already registered
            return false;
        }

        repository.save(user);//if not then store it in the table
        return true;
    }

    public User login(String email, String password) {

        return repository.findByEmail(email)//find the user who has already registered and log them in
                .filter(user -> user.getPassword().equals(password))
                .orElse(null);
    }
    public User login(LoginRequest request) {

        return repository.findByEmailAndPassword(
                request.getEmail(),
                request.getPassword()
        );

    }

}