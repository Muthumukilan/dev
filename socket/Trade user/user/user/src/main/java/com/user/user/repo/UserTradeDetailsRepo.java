package com.user.user.repo;

import com.user.user.model.UserTradeDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserTradeDetailsRepo extends JpaRepository<UserTradeDetails,Integer> {
    Optional<UserTradeDetails> findById(int id);
}
