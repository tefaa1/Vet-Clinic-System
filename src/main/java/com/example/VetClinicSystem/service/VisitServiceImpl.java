package com.example.VetClinicSystem.service;

import com.example.VetClinicSystem.dto.visit.VisitRequestDto;
import com.example.VetClinicSystem.dto.visit.VisitResponseDto;
import com.example.VetClinicSystem.entity.Clinic;
import com.example.VetClinicSystem.entity.Doctor;
import com.example.VetClinicSystem.entity.Pet;
import com.example.VetClinicSystem.entity.Visit;
import com.example.VetClinicSystem.exception.ResourceNotFoundException;
import com.example.VetClinicSystem.mapper.VisitMapper;
import com.example.VetClinicSystem.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class VisitServiceImpl implements VisitService{

    private final PetRepository petRepository;
    private final DoctorRepository doctorRepository;
    private final ClinicRepository clinicRepository;
    private final VisitRepository visitRepository;
    private final VisitMapper visitMapper;

    @Override
    public VisitResponseDto createVisit(VisitRequestDto visitRequestDto) {

        Long petId = visitRequestDto.getPetId();
        Pet pet = petRepository.findById(petId)
                .orElseThrow(() -> new ResourceNotFoundException("Pet not found with id: " + petId));

        Long doctorId = visitRequestDto.getDoctorId();
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + doctorId));

        Long clinicId = visitRequestDto.getClinicId();
        Clinic clinic = clinicRepository.findById(clinicId)
                .orElseThrow(() -> new ResourceNotFoundException("Clinic not found with id: " + clinicId));

        Visit visit = visitMapper.toEntity(visitRequestDto);
        visit.setPet(pet);
        visit.setDoctor(doctor);
        visit.setClinic(clinic);

        Visit savedVisit = visitRepository.save(visit);
        return visitMapper.toResponse(savedVisit);
    }

    @Override
    public VisitResponseDto getVisitById(Long id) {

        Visit visit = visitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Visit not found with id: " + id));

        return visitMapper.toResponse(visit);
    }
}
