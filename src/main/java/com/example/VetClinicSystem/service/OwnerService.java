package com.example.VetClinicSystem.service;

import com.example.VetClinicSystem.dto.owner.OwnerRequestDto;
import com.example.VetClinicSystem.dto.owner.OwnerResponseDto;
import com.example.VetClinicSystem.dto.pet.PetResponseDto;

import java.util.List;

public interface OwnerService {

    OwnerResponseDto createOwner(OwnerRequestDto ownerRequestDto);

    OwnerResponseDto getOwnerById(Long id);

    List<PetResponseDto>getPetsByOwnerId(Long id);
}
