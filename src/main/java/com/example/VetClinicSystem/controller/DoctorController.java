package com.example.VetClinicSystem.controller;

import com.example.VetClinicSystem.dto.doctor.DoctorRequestDto;
import com.example.VetClinicSystem.dto.doctor.DoctorResponseDto;
import com.example.VetClinicSystem.service.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @PostMapping
    public ResponseEntity<DoctorResponseDto>create(@Valid @RequestBody DoctorRequestDto doctorRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.createDoctor(doctorRequestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorResponseDto>getById(@PathVariable Long id){
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }
}
