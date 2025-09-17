package com.example.VetClinicSystem.service;

import com.example.VetClinicSystem.dto.pet.PetRequestDto;
import com.example.VetClinicSystem.dto.pet.PetResponseDto;

public interface PetService {

    PetResponseDto createPet(PetRequestDto petRequestDto);

    PetResponseDto getPetById(Long id);
}
