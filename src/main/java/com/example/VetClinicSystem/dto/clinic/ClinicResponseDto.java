package com.example.VetClinicSystem.dto.clinic;

import com.example.VetClinicSystem.dto.socialnetwork.SocialNetworkResponseDto;
import com.example.VetClinicSystem.dto.workingshedule.WorkingScheduleResponseDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ClinicResponseDto {

    private Long id;

    private String name;

    private String address;

    private String phone;

    private String email;

    private List<WorkingScheduleResponseDto> workingSchedules;

    private List<SocialNetworkResponseDto>socialNetworks;
}
