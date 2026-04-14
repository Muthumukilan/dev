package com.example.Pets_Ms.controller;


import com.example.Pets_Ms.model.Pets;
import com.example.Pets_Ms.repo.PetTypeStats;
import com.example.Pets_Ms.repo.PetTypeStats1;
import com.example.Pets_Ms.service.PetsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class controller {

    @Autowired
    private PetsService petsService;

    @PostMapping("/add")
    public ResponseEntity<Object> addPets(@RequestBody Pets pets){
        return petsService.addPets(pets);
    }

    @GetMapping("/get")
    public ResponseEntity<List<Pets>> getPets(){
        return petsService.getPets();
    }

    @GetMapping("/get/{id}")
    public  ResponseEntity<Optional<Pets>> getById(@PathVariable int id){
        return petsService.getById(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Pets> updatePet(@PathVariable int id,@RequestBody Pets pets){
        return petsService.update(pets,id);
    }

    @GetMapping("/sort/{sortBy}/{orderBy}")
    public ResponseEntity<List<Pets>> sort(@PathVariable String sortBy,@PathVariable String orderBy){
        return petsService.sortPets(sortBy,orderBy);
    }

    @GetMapping("/avg-price-by-type")
    public ResponseEntity<List<PetTypeStats>> getAvgPriceByType() {
        return petsService.findAveragePriceByType();
    }
    @GetMapping("/count-by-type")
    public List<PetTypeStats1> getCountByType() {
        return petsService.countPetsByType();
    }
}
