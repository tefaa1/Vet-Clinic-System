package com.example.VetClinicSystem.dto.pet;

import com.example.VetClinicSystem.dto.photo.PhotoResponseDto;
import com.example.VetClinicSystem.entity.Enum.Gender;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PetResponseDto {

    private Long id;

    private String name;

    private Gender gender;

    private LocalDate dateOfBirth;

    private String animalKind;

    private Double weight;

    private List<PhotoResponseDto> photos;

    private Long ownerId;
}
