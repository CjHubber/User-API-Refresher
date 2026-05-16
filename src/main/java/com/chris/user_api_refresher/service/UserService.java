package com.chris.user_api_refresher.service;

import com.chris.user_api_refresher.dto.CreateUserRequest;
import com.chris.user_api_refresher.model.User;
import com.chris.user_api_refresher.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service


public class UserService {
    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User getUserById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("User not found: " + id));
    }

    public List<User> findAll() {
        return repo.findAll();
    }

    public User create(CreateUserRequest req) {
        User user = User.builder()
                .email(req.getEmail())
                .firstName(req.getFirstName())
                .lastName(req.getLastName())
                .build();
        return repo.save(user);
    }
}