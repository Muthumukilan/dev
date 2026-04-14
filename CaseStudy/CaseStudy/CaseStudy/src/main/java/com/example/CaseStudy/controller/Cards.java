package com.example.CaseStudy.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.CaseStudy.repo.CardsRepo;
import com.example.CaseStudy.request.CardsReq;

@CrossOrigin
@RestController
public class Cards {
	
	@Autowired
	CardsRepo cardsRepo;
	
	@PostMapping("/card")
	public void postCard(@RequestBody com.example.CaseStudy.model.Cards card) {
		cardsRepo.save(card);
	}
	@GetMapping("/card")
	public List<com.example.CaseStudy.model.Cards> getCard() {
		return cardsRepo.findAll();
	}
	
}
