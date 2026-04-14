package com.user.user.repo;

import com.user.user.model.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserAccountRepo extends JpaRepository<UserAccount,Integer> {
    Optional<UserAccount> findById(int id);
}
