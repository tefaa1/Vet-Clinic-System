package com.example.VetClinicSystem.mapper;

import com.example.VetClinicSystem.dto.visit.VisitRequestDto;
import com.example.VetClinicSystem.dto.visit.VisitResponseDto;
import com.example.VetClinicSystem.entity.Visit;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VisitMapper {

    @Mapping(target = "id",ignore = true)
    Visit toEntity(VisitRequestDto visitRequestDto);

    @Mapping(source = "pet.id",target = "petId")
    @Mapping(source = "doctor.id",target = "doctorId")
    @Mapping(source = "clinic.id",target = "clinicId")
    VisitResponseDto toResponse(Visit visit);
}
