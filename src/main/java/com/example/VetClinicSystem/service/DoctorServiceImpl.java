package com.example.VetClinicSystem.service;

import com.example.VetClinicSystem.dto.doctor.DoctorRequestDto;
import com.example.VetClinicSystem.dto.doctor.DoctorResponseDto;
import com.example.VetClinicSystem.entity.Clinic;
import com.example.VetClinicSystem.entity.Doctor;
import com.example.VetClinicSystem.exception.ResourceNotFoundException;
import com.example.VetClinicSystem.mapper.DoctorMapper;
import com.example.VetClinicSystem.repository.ClinicRepository;
import com.example.VetClinicSystem.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService{

    private final DoctorRepository doctorRepository;
    private final ClinicRepository clinicRepository;
    private final DoctorMapper doctorMapper;
    @Override
    public DoctorResponseDto createDoctor(DoctorRequestDto doctorRequestDto) {

        Doctor doctor = doctorMapper.toEntity(doctorRequestDto);

        Long clinicId = doctorRequestDto.getClinicId();
        if(clinicId != null){
            Clinic clinic = clinicRepository.findById(clinicId)
                    .orElseThrow(() -> new ResourceNotFoundException("Clinic not found with id: " + clinicId));

            doctor.setClinic(clinic);
        }

        Doctor savedDoctor = doctorRepository.save(doctor);
        return doctorMapper.toResponse(savedDoctor);
    }

    @Override
    @Transactional(readOnly = true)
    public DoctorResponseDto getDoctorById(Long id) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));

        return doctorMapper.toResponse(doctor);
    }
}
