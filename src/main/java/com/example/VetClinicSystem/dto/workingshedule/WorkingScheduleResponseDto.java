package com.example.VetClinicSystem.dto.workingshedule;

import com.example.VetClinicSystem.entity.Enum.DayOfWeek;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WorkingScheduleResponseDto {

    private Long id;

    private DayOfWeek day;

    private LocalTime startTime;

    private LocalTime endTime;
}
