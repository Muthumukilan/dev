package com.example.Pets_Ms.repo;

import com.example.Pets_Ms.model.Pets;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PetsRepo extends JpaRepository<Pets,Integer> {
    Optional<Pets> getById(int id);

    List<Pets> findAllSortBy(Sort sort);

    @Query("SELECT p.type AS type, AVG(p.price) AS averagePrice FROM Pets p GROUP BY p.type")
    List<PetTypeStats> findAveragePriceByTypeSortBy(Sort sort);

    @Query("SELECT p.type AS type, COUNT(p) AS count FROM Pets p GROUP BY p.type")
    List<PetTypeStats1> countPetsByType();

}
