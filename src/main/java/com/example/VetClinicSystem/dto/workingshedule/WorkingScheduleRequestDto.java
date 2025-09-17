package com.example.VetClinicSystem.dto.workingshedule;

import com.example.VetClinicSystem.entity.Enum.DayOfWeek;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WorkingScheduleRequestDto {

    @NotNull
    @Enumerated(EnumType.STRING)
    private DayOfWeek day;

    @NotNull
    private LocalTime startTime;

    @NotNull
    private LocalTime endTime;
}
