package com.example.VetClinicSystem.controller;

import com.example.VetClinicSystem.dto.clinic.ClinicRequestDto;
import com.example.VetClinicSystem.dto.clinic.ClinicResponseDto;
import com.example.VetClinicSystem.dto.doctor.DoctorResponseDto;
import com.example.VetClinicSystem.service.ClinicService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clinics")
@RequiredArgsConstructor
public class ClinicController {

    private final ClinicService clinicService;

    @PostMapping
    public ResponseEntity<ClinicResponseDto> create(@Valid @RequestBody ClinicRequestDto clinicRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(clinicService.createClinic(clinicRequestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClinicResponseDto>getById(@PathVariable Long id){
        return ResponseEntity.ok(clinicService.getClinicById(id));
    }

    @GetMapping("/{id}/doctors")
    public ResponseEntity<List<DoctorResponseDto>>getDoctorsByClinicId(@PathVariable Long id){
        return ResponseEntity.ok(clinicService.getDoctorsByClinicId(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<ClinicResponseDto>>searchClinics(
            @RequestParam(required = false)String phone,
            @RequestParam(required = false)String address){

        return ResponseEntity.ok(clinicService.searchClinics(phone,address));
    }

    @PutMapping("/{clinicId}/doctors/{doctorId}/assign")
    ResponseEntity<Void>assignDoctor(
            @PathVariable Long clinicId,
            @PathVariable Long doctorId){

        clinicService.assignDoctor(clinicId,doctorId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/doctors/{doctorId}/deAssign")
    ResponseEntity<Void>deAssignDoctor(@PathVariable Long doctorId){

        clinicService.deAssignDoctor(doctorId);
        return ResponseEntity.noContent().build();
    }
}
