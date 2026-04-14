package com.example.spring.security2.repo;

import com.example.spring.security2.model.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserDetailsRepo extends JpaRepository<UserDetails,Integer> {
    public Optional<UserDetails> findByUsername(String username);
}
