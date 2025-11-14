package com.studentmanagement.demo.Service;

import com.studentmanagement.demo.DTO.UserDto;
import com.studentmanagement.demo.Entity.User;
import com.studentmanagement.demo.Repository.userDetailsRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final userDetailsRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public UserService(userDetailsRepository userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(UserDto userDto) {
        // Check if username already exists
        if (userRepo.findByUsername(userDto.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }

        // Create new user
        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setRole(userDto.getRole());

        // Save user
        return userRepo.save(user);
    }

    public User createAdmin(UserDto userDto) {
        if (userRepo.findByUsername(userDto.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }

        User admin = new User();
        admin.setUsername(userDto.getUsername());
        admin.setPassword(passwordEncoder.encode(userDto.getPassword()));
        admin.setRole("ADMIN");
        return userRepo.save(admin);
    }
}
