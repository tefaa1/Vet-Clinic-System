package com.example.VetClinicSystem.dto.owner;

import com.example.VetClinicSystem.entity.Enum.Gender;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OwnerResponseDto {

    private Long id;

    private String name;

    private String email;

    private String phone;

    private Gender gender;

    private String address;
}
