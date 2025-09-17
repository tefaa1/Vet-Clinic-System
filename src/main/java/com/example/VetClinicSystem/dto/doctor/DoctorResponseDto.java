package com.example.VetClinicSystem.dto.doctor;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DoctorResponseDto {

    private Long id;

    private String name;

    private String phone;

    private String photo;

    private String bio;

    private Long clinicId;
}
