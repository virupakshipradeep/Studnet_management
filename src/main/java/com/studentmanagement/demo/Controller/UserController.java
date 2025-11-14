package com.studentmanagement.demo.Controller;

import com.studentmanagement.demo.DTO.UserDto;
import com.studentmanagement.demo.Entity.User;
import com.studentmanagement.demo.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody UserDto userDto) {
        userService.registerUser(userDto);
        return ResponseEntity.ok("User registered successfully!");
    }

    @PostMapping("/create-admin")
    public ResponseEntity<User> createAdmin(@RequestBody UserDto userDto) {
        return ResponseEntity.ok(userService.createAdmin(userDto));
    }

}
