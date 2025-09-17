package com.example.VetClinicSystem.controller;

import com.example.VetClinicSystem.dto.pet.PetRequestDto;
import com.example.VetClinicSystem.dto.pet.PetResponseDto;
import com.example.VetClinicSystem.service.PetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pets")
@RequiredArgsConstructor
public class PetController {

    private final PetService petService;

    @PostMapping
    public ResponseEntity<PetResponseDto> create(@Valid @RequestBody PetRequestDto petRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(petService.createPet(petRequestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PetResponseDto>getById(@PathVariable Long id){
        return ResponseEntity.ok(petService.getPetById(id));
    }
}
