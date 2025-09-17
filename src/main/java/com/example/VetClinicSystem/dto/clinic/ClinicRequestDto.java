package com.example.VetClinicSystem.dto.clinic;

import com.example.VetClinicSystem.dto.socialnetwork.SocialNetworkRequestDto;
import com.example.VetClinicSystem.dto.workingshedule.WorkingScheduleRequestDto;
import com.example.VetClinicSystem.entity.SocialNetwork;
import com.example.VetClinicSystem.entity.WorkingSchedule;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ClinicRequestDto {

    @NotBlank
    private String name;

    @NotBlank
    private String address;

    @NotBlank
    private String phone;

    @NotBlank
    @Email
    private String email;

    @NotNull
    private List<WorkingScheduleRequestDto> workingSchedules;

    @NotNull
    private List<SocialNetworkRequestDto>socialNetworks;
}
