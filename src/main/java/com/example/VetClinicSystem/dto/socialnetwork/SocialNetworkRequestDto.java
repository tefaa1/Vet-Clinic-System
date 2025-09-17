package com.example.VetClinicSystem.dto.socialnetwork;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SocialNetworkRequestDto {

    @NotBlank
    private String platform;

    @NotBlank
    private String url;
}
