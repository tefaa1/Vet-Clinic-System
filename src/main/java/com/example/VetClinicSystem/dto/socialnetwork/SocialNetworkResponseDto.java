package com.example.VetClinicSystem.dto.socialnetwork;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SocialNetworkResponseDto {

    private Long id;

    private String platform;

    private String url;
}
