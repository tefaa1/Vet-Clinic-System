package com.example.VetClinicSystem.controller;

import com.example.VetClinicSystem.dto.doctor.DoctorRequestDto;
import com.example.VetClinicSystem.dto.doctor.DoctorResponseDto;
import com.example.VetClinicSystem.dto.visit.VisitRequestDto;
import com.example.VetClinicSystem.dto.visit.VisitResponseDto;
import com.example.VetClinicSystem.repository.VisitRepository;
import com.example.VetClinicSystem.service.VisitService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/visits")
@RequiredArgsConstructor
public class VisitController {

    private final VisitService visitService;

    @PostMapping
    public ResponseEntity<VisitResponseDto> create(@Valid @RequestBody VisitRequestDto visitRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(visitService.createVisit(visitRequestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<VisitResponseDto>getById(@PathVariable Long id){
        return ResponseEntity.ok(visitService.getVisitById(id));
    }
}
