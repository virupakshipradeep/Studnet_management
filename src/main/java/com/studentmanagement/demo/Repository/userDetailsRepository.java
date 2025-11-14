package com.studentmanagement.demo.Repository;

import com.studentmanagement.demo.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

@Repository
public interface userDetailsRepository extends JpaRepository<User,Long> {
    Optional<User> findByUsername(String name);

}
