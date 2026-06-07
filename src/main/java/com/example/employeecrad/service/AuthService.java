package com.example.employeecrad.service;
 
import com.example.employeecrad.entity.User;
import com.example.employeecrad.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
 
import java.util.Optional;
 
@Service
public class AuthService {
 
    private final UserRepository userRepo;
    private final BCryptPasswordEncoder encoder;
 
    public AuthService(UserRepository userRepo, BCryptPasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.encoder  = encoder;
    }
 
    // Register a new user
    public User register(String username, String rawPassword, String role) {
        if (userRepo.findByUsername(username).isPresent()) {
            throw new RuntimeException("Username already exists");
        }
        User user = new User(username, encoder.encode(rawPassword), role);
        return userRepo.save(user);
    }
 
    // Login - returns user if credentials match, else throws
    public User login(String username, String rawPassword) {
        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));
        if (!encoder.matches(rawPassword, user.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }
        return user;
    }
}
 