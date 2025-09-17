package com.example.VetClinicSystem.dto.visit;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VisitResponseDto {

    private Long id;

    private LocalDate date;

    private Long petId;

    private Long doctorId;

    private Long clinicId;
}
