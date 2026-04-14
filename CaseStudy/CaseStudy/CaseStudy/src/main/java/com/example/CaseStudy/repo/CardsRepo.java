package com.example.CaseStudy.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CaseStudy.model.Cards;

@Repository
public interface CardsRepo extends JpaRepository<Cards, Long>{
	
}
