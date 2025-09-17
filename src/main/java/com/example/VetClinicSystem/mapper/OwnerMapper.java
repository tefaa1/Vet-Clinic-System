package com.example.VetClinicSystem.mapper;

import com.example.VetClinicSystem.dto.owner.OwnerRequestDto;
import com.example.VetClinicSystem.dto.owner.OwnerResponseDto;
import com.example.VetClinicSystem.entity.Owner;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OwnerMapper {

    @Mapping(target = "id",ignore = true)
    @Mapping(target = "pets",ignore = true)
    Owner toEntity(OwnerRequestDto ownerRequestDto);

    OwnerResponseDto toResponse(Owner owner);
}
