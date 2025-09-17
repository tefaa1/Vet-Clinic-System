package com.example.VetClinicSystem.service;

import com.example.VetClinicSystem.dto.pet.PetRequestDto;
import com.example.VetClinicSystem.dto.pet.PetResponseDto;
import com.example.VetClinicSystem.entity.Owner;
import com.example.VetClinicSystem.entity.Pet;
import com.example.VetClinicSystem.exception.ResourceNotFoundException;
import com.example.VetClinicSystem.mapper.PetMapper;
import com.example.VetClinicSystem.repository.OwnerRepository;
import com.example.VetClinicSystem.repository.PetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class PetServiceImpl implements PetService {

    private final PetRepository petRepository;
    private final OwnerRepository ownerRepository;
    private final PetMapper petMapper;
    @Override
    public PetResponseDto createPet(PetRequestDto petRequestDto) {

        Long ownerId = petRequestDto.getOwnerId();
        Owner owner = ownerRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Owner not found with id: " + ownerId));

        Pet pet = petMapper.toEntity(petRequestDto);
        pet.setOwner(owner);

        Pet savedPet = petRepository.save(pet);
        return petMapper.toResponse(savedPet);
    }

    @Override
    @Transactional(readOnly = true)
    public PetResponseDto getPetById(Long id) {
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pet not found with id: " + id));

        return petMapper.toResponse(pet);
    }
}
