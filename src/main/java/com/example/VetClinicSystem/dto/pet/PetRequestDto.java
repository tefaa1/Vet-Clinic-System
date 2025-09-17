package com.example.VetClinicSystem.dto.pet;

import com.example.VetClinicSystem.dto.photo.PhotoRequestDto;
import com.example.VetClinicSystem.entity.Enum.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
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
public class PetRequestDto {

    @NotBlank
    private String name;

    @NotNull
    private Gender gender;

    @NotNull
    @PastOrPresent
    private LocalDate dateOfBirth;

    @NotBlank
    private String animalKind;

    @NotNull
    private Double weight;

    @NotNull
    private List<PhotoRequestDto> photos;

    @NotNull
    private Long ownerId;
}
