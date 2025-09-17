package com.example.VetClinicSystem.mapper;

import com.example.VetClinicSystem.dto.socialnetwork.SocialNetworkRequestDto;
import com.example.VetClinicSystem.dto.socialnetwork.SocialNetworkResponseDto;
import com.example.VetClinicSystem.entity.SocialNetwork;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SocialNetworkMapper {

    @Mapping(target = "id",ignore = true)
    SocialNetwork toEntity(SocialNetworkRequestDto socialNetworkRequestDto);

    SocialNetworkResponseDto toResponse(SocialNetwork socialNetwork);
}
