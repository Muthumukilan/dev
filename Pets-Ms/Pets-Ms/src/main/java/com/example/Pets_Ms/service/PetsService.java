package com.example.Pets_Ms.service;

import com.example.Pets_Ms.model.Pets;
import com.example.Pets_Ms.repo.PetTypeStats;
import com.example.Pets_Ms.repo.PetTypeStats1;
import com.example.Pets_Ms.repo.PetsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PetsService {
    @Autowired
    private PetsRepo petsRepo;

    public ResponseEntity<Object> addPets(Pets pets){
        if(pets!=null){
            Pets pet = petsRepo.save(pets);
            return ResponseEntity.ok(pet);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    public ResponseEntity<List<Pets>> getPets(){
        List<Pets> allPets = petsRepo.findAll();
        if (null!= allPets){
            return ResponseEntity.ok(allPets);
        }
        return (ResponseEntity<List<Pets>>) ResponseEntity.status(HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<Optional<Pets>> getById(int id){
        Optional<Pets> pet = petsRepo.findById(id);
        if(null != pet){
            return ResponseEntity.ok(pet);
        }
        return ResponseEntity.status(400).build();
    }

    public ResponseEntity<Pets> update(Pets pets,int id){
        Optional<Pets> oldPet = petsRepo.findById(id);
        if (!oldPet.isEmpty()){
            Pets pet = oldPet.get();
            pet.setId(pet.getId());
            pet.setAge(pets.getAge());
            pet.setBreed(pets.getBreed());
            pet.setName(pets.getName());
            pet.setLifespan(pets.getLifespan());
            pet.setType(pets.getType());
            pet.setDateOfBirth(pets.getDateOfBirth());
            pet.setPrice(pets.getPrice());
            pet.setWeight(pets.getWeight());
            petsRepo.save(pet);
            return ResponseEntity.ok(pet);
        }
        return ResponseEntity.badRequest().build();
    }

    public ResponseEntity<List<Pets>> sortPets(String sortBy,String orderBy){
        Sort sort = Sort.by(sortBy).ascending();
        Sort sort1 = Sort.by(sortBy).descending();
        if(orderBy.equals("asc")){
            List<Pets> pets = petsRepo.findAllSortBy(sort);
            return ResponseEntity.ok(pets);
        }
        else {
            List<Pets> pets = petsRepo.findAllSortBy(sort1);
            return ResponseEntity.ok(pets);
        }
    }


    public ResponseEntity<List<PetTypeStats>> findAveragePriceByType() {
        Sort sort = Sort.by("type").descending();
        return ResponseEntity.ok(petsRepo.findAveragePriceByTypeSortBy(sort));
    }

    public List<PetTypeStats1> countPetsByType() {
        return petsRepo.countPetsByType();
    }
}
