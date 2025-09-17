package com.example.VetClinicSystem.service;

import com.example.VetClinicSystem.dto.owner.OwnerRequestDto;
import com.example.VetClinicSystem.dto.owner.OwnerResponseDto;
import com.example.VetClinicSystem.dto.pet.PetResponseDto;
import com.example.VetClinicSystem.entity.Owner;
import com.example.VetClinicSystem.exception.ResourceNotFoundException;
import com.example.VetClinicSystem.mapper.OwnerMapper;
import com.example.VetClinicSystem.mapper.PetMapper;
import com.example.VetClinicSystem.repository.OwnerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class OwnerServiceImpl implements OwnerService{

    private final OwnerRepository ownerRepository;
    private final OwnerMapper ownerMapper;
    private final PetMapper petMapper;
    @Override
    public OwnerResponseDto createOwner(OwnerRequestDto ownerRequestDto) {
        Owner owner = ownerMapper.toEntity(ownerRequestDto);
        Owner savedOwner = ownerRepository.save(owner);

        return ownerMapper.toResponse(savedOwner);
    }

    @Override
    @Transactional(readOnly = true)
    public OwnerResponseDto getOwnerById(Long id) {
        Owner owner = ownerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Owner not found with id: " + id));

        return ownerMapper.toResponse(owner);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PetResponseDto> getPetsByOwnerId(Long id) {

        Owner owner = ownerRepository.findByIdWithPets(id)
                .orElseThrow(() -> new ResourceNotFoundException("Owner not found with id: " + id));

        return owner.getPets()
                .stream()
                .map(petMapper::toResponse)
                .collect(Collectors.toList());
    }
}
