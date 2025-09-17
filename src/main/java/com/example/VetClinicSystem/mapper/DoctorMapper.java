package com.example.VetClinicSystem.mapper;

import com.example.VetClinicSystem.dto.doctor.DoctorRequestDto;
import com.example.VetClinicSystem.dto.doctor.DoctorResponseDto;
import com.example.VetClinicSystem.entity.Doctor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DoctorMapper {

    @Mapping(target = "id",ignore = true)
    @Mapping(target = "visits",ignore = true)
    @Mapping(target = "clinic",ignore = true)
    Doctor toEntity(DoctorRequestDto doctorRequestDto);

    @Mapping(source = "clinic.id", target = "clinicId")
    DoctorResponseDto toResponse(Doctor doctor);
}
