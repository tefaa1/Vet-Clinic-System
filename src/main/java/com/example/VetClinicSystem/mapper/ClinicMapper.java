package com.example.VetClinicSystem.mapper;

import com.example.VetClinicSystem.dto.clinic.ClinicRequestDto;
import com.example.VetClinicSystem.dto.clinic.ClinicResponseDto;
import com.example.VetClinicSystem.entity.Clinic;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring" ,uses = {SocialNetworkMapper.class, WorkingScheduleMapper.class})
public interface ClinicMapper {

    @Mapping(target = "id",ignore = true)
    @Mapping(target = "visits",ignore = true)
    @Mapping(target = "doctors",ignore = true)
    Clinic toEntity(ClinicRequestDto clinicRequestDto);

    ClinicResponseDto toResponse(Clinic clinic);
}
