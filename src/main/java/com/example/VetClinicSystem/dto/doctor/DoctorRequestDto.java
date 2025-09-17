package com.example.VetClinicSystem.dto.doctor;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorRequestDto {

    @NotBlank
    private String name;

    @NotBlank
    private String phone;

    @NotBlank
    private String photo;

    @NotBlank
    private String bio;

    private Long clinicId;
}
