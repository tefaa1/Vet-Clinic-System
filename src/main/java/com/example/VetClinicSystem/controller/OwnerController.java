package com.example.VetClinicSystem.controller;

import com.example.VetClinicSystem.dto.owner.OwnerRequestDto;
import com.example.VetClinicSystem.dto.owner.OwnerResponseDto;
import com.example.VetClinicSystem.dto.pet.PetRequestDto;
import com.example.VetClinicSystem.dto.pet.PetResponseDto;
import com.example.VetClinicSystem.service.OwnerService;
import jakarta.validation.Valid;
import jdk.dynalink.linker.LinkerServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/owners")
@RequiredArgsConstructor
public class OwnerController {

    private final OwnerService ownerService;

    @PostMapping
    public ResponseEntity<OwnerResponseDto> create(@Valid @RequestBody OwnerRequestDto ownerRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(ownerService.createOwner(ownerRequestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OwnerResponseDto>getById(@PathVariable Long id){
        return ResponseEntity.ok(ownerService.getOwnerById(id));
    }

    @GetMapping("/{id}/pets")
    public ResponseEntity<List<PetResponseDto>>getPetsByOwnerId(@PathVariable Long id){
        return ResponseEntity.ok(ownerService.getPetsByOwnerId(id));
    }
}
