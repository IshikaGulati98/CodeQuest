package service;

import model.User;
import repository.UserRepository;

public class UserService {

    private final UserRepository repository;

    public UserService() {
        repository = new UserRepository();
    }

    public boolean register(User user) {

        return repository.registerUser(user);

    }
    public User login(String email, String password) {

        return repository.loginUser(email, password);

    }

}