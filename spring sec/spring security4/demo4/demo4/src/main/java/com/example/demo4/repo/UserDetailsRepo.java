package com.example.demo4.repo;

import com.example.demo4.model.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserDetailsRepo extends JpaRepository<UserDetails,Integer> {
    public Optional<UserDetails> findByUsername(String username);
}
