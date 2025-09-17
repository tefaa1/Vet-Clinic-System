package com.example.VetClinicSystem.service;

import com.example.VetClinicSystem.dto.clinic.ClinicRequestDto;
import com.example.VetClinicSystem.dto.clinic.ClinicResponseDto;
import com.example.VetClinicSystem.dto.doctor.DoctorResponseDto;
import com.example.VetClinicSystem.entity.Clinic;
import com.example.VetClinicSystem.entity.Doctor;
import com.example.VetClinicSystem.exception.BadRequestException;
import com.example.VetClinicSystem.exception.ResourceNotFoundException;
import com.example.VetClinicSystem.mapper.ClinicMapper;
import com.example.VetClinicSystem.mapper.DoctorMapper;
import com.example.VetClinicSystem.repository.ClinicRepository;
import com.example.VetClinicSystem.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class ClinicServiceImpl implements ClinicService{

    private final ClinicRepository clinicRepository;
    private final ClinicMapper clinicMapper;
    private final DoctorMapper doctorMapper;
    private final DoctorRepository doctorRepository;

    @Override
    public ClinicResponseDto createClinic(ClinicRequestDto clinicRequestDto) {

        Clinic clinic = clinicMapper.toEntity(clinicRequestDto);
        Clinic savedClinic = clinicRepository.save(clinic);

        return clinicMapper.toResponse(savedClinic);
    }

    @Override
    @Transactional(readOnly = true)
    public ClinicResponseDto getClinicById(Long id) {

        Clinic clinic = clinicRepository.getClinicByIdWithWorkingSchedulesAndSocialNetwork(id)
                .orElseThrow(() -> new ResourceNotFoundException("Clinic not found with id: " + id));

        return clinicMapper.toResponse(clinic);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DoctorResponseDto> getDoctorsByClinicId(Long id) {

        Clinic clinic = clinicRepository.getClinicByIdWithWorkingSchedulesAndSocialNetwork(id)
                .orElseThrow(() -> new ResourceNotFoundException("Clinic not found with id: " + id));

        return clinic.getDoctors()
                .stream()
                .map(doctorMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClinicResponseDto> searchClinics(String phone, String address) {

        List<Clinic>clinics = clinicRepository.searchByPhoneOrAddress(phone,address);

        return clinics.stream()
                .map(clinicMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void assignDoctor(Long clinicId, Long doctorId) {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + doctorId));

        if(doctor.getClinic() != null){
            throw new BadRequestException("Doctor already assigned to a clinic");
        }

        Clinic clinic = clinicRepository.findById(clinicId)
                .orElseThrow(() -> new ResourceNotFoundException("Clinic not found with id: " + clinicId));

        doctor.setClinic(clinic);
        doctorRepository.save(doctor);
    }

    @Override
    public void deAssignDoctor(Long doctorId) {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + doctorId));

        if(doctor.getClinic() == null){
            throw new BadRequestException("Doctor has no clinic");
        }

        doctor.setClinic(null);
        doctorRepository.save(doctor);
    }
}
