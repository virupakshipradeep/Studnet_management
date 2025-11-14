package com.studentmanagement.demo.Service;

import com.studentmanagement.demo.Entity.User;
import com.studentmanagement.demo.Repository.userDetailsRepository;
import com.studentmanagement.demo.Repository.userDetailsRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UserDetailsRepositoryReactiveAuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserDetailsInitializer {

    @Bean
    public CommandLineRunner createAdminUser(userDetailsRepository userRepository, PasswordEncoder passwordEncoder){

        return  args->{
            if(userRepository.findByUsername("admin1").isEmpty()){
                User admin=new User();
                admin.setUsername("admin1");
                admin.setPassword(passwordEncoder.encode("admin1234"));
                admin.setRole("ADMIN");

                userRepository.save(admin);
                System.out.println("Default admin user created");

            }
        };

    }

}
