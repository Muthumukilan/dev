package com.user.user.repo;

import com.user.user.model.ProfitLoss;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProfitLossRepo extends JpaRepository<ProfitLoss,Integer> {
    Optional<List<ProfitLoss>> findAllById(int id);
}
