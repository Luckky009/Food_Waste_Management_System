package com.example.foodwastemanager.service;

import com.example.foodwastemanager.model.User;
import com.example.foodwastemanager.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.util.Optional;

public class UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public User registerUser(User user){
        user.setPassword(encoder.encode(user.getPassword()));
        if(user.getRole()==null) user.setRole("ROLE_DONOR");
        return userRepository.save(user);
    }

    public Optional<User> findByEmail(String email){
        return userRepository.findByEmail(email);
    }
}
