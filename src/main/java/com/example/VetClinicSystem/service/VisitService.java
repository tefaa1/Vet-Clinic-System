package com.example.VetClinicSystem.service;

import com.example.VetClinicSystem.dto.visit.VisitRequestDto;
import com.example.VetClinicSystem.dto.visit.VisitResponseDto;

public interface VisitService {

    VisitResponseDto createVisit(VisitRequestDto visitRequestDto);

    VisitResponseDto getVisitById(Long id);
}
