package com.example.loginbackend.service;

import com.example.loginbackend.entity.User;
import com.example.loginbackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // ✅ Create (Insert)
    public User register(User user) {
        return userRepository.save(user);
    }

    // ✅ Read All
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ✅ Read by ID
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    // ✅ Update
    public User updateUser(Long id, User userDetails) {
        User user = userRepository.findById(id).orElseThrow();
        user.setUsername(userDetails.getUsername());
        user.setPassword(userDetails.getPassword());
        return userRepository.save(user);
    }

    // ✅ Delete
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // ✅ Login
    public boolean login(String username, String password) {
        User user = userRepository.findByUsernameAndPassword(username, password);
        return user != null;
    }
}
