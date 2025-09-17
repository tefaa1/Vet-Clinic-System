package com.example.VetClinicSystem.mapper;

import com.example.VetClinicSystem.dto.photo.PhotoRequestDto;
import com.example.VetClinicSystem.dto.photo.PhotoResponseDto;
import com.example.VetClinicSystem.entity.Photo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PhotoMapper {

    @Mapping(target = "id",ignore = true)
    Photo toEntity(PhotoRequestDto photoRequestDto);

    PhotoResponseDto toResponse(Photo photo);
}
