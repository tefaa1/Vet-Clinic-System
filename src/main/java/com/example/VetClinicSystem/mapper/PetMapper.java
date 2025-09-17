package com.example.VetClinicSystem.mapper;

import com.example.VetClinicSystem.dto.pet.PetRequestDto;
import com.example.VetClinicSystem.dto.pet.PetResponseDto;
import com.example.VetClinicSystem.entity.Pet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring" ,uses = PhotoMapper.class)
public interface PetMapper {

    @Mapping(target = "id",ignore = true)
    @Mapping(target = "owner",ignore = true)
    @Mapping(target = "visits",ignore = true)
    Pet toEntity(PetRequestDto petRequestDto);

    @Mapping(target = "ownerId",source = "owner.id")
    PetResponseDto toResponse(Pet pet);
}
