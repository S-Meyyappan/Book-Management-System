package com.springboot.book.repository;

import com.springboot.book.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.security.core.userdetails.UserDetails;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query("""
            SELECT u from User u WHERE u.email =: email and u.isActive = true
            """)
    UserDetails loadUserByUsername(String email);
}
