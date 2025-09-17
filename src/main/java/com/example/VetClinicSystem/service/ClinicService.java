package com.example.VetClinicSystem.service;

import com.example.VetClinicSystem.dto.clinic.ClinicRequestDto;
import com.example.VetClinicSystem.dto.clinic.ClinicResponseDto;
import com.example.VetClinicSystem.dto.doctor.DoctorResponseDto;

import java.util.List;

public interface ClinicService {

    ClinicResponseDto createClinic(ClinicRequestDto clinicRequestDto);

    ClinicResponseDto getClinicById(Long id);

    List<DoctorResponseDto>getDoctorsByClinicId(Long id);

    List<ClinicResponseDto>searchClinics(String phone,String address);

    void assignDoctor(Long clinicId,Long doctorId);

    void deAssignDoctor(Long doctorId);
}
