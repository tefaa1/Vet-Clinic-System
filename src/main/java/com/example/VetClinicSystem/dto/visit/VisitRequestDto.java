package com.example.VetClinicSystem.dto.visit;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VisitRequestDto {

    @NotNull
    @Future
    private LocalDate date;

    @NotNull
    private Long petId;

    @NotNull
    private Long doctorId;

    @NotNull
    private Long clinicId;
}
