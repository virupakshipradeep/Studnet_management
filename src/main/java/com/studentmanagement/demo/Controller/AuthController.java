package com.studentmanagement.demo.Controller;


import com.studentmanagement.demo.Entity.Authuser;
import com.studentmanagement.demo.Util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class AuthController {
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    JwtUtil jwtUtil;


    @PostMapping("/Authenticate")
    public String generateJwtToken(@RequestBody Authuser authuser){

        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authuser.getUsername(), authuser.getPassword()));

            return jwtUtil.generateToken(authuser.getUsername());
        }
        catch (Exception e){
            throw  e;
        }

    }
}
