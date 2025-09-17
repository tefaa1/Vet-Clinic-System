package com.example.VetClinicSystem.service;

import com.example.VetClinicSystem.dto.doctor.DoctorRequestDto;
import com.example.VetClinicSystem.dto.doctor.DoctorResponseDto;

public interface DoctorService {

    DoctorResponseDto createDoctor(DoctorRequestDto doctorRequestDto);

    DoctorResponseDto getDoctorById(Long id);
}
