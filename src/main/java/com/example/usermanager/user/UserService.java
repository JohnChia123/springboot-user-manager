package com.example.usermanager.user;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    // Spring Boot dependency injection happens here
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(String username, String nickname) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }

        if (nickname == null || nickname.isBlank()) {
            nickname = username;
        }

        return userRepository.save(username, nickname);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(long id) {
        return userRepository.findById(id);
    }

    public User updateNickname(long id, String nickname) {
        if (nickname == null || nickname.isBlank()) {
            throw new IllegalArgumentException("Nickname cannot be empty");
        }

        return userRepository.updateNickname(id, nickname);
    }

    public boolean deleteUser(long id) {
        return userRepository.deleteById(id);
    }
}