package com.example.VetClinicSystem.mapper;

import com.example.VetClinicSystem.dto.workingshedule.WorkingScheduleRequestDto;
import com.example.VetClinicSystem.dto.workingshedule.WorkingScheduleResponseDto;
import com.example.VetClinicSystem.entity.WorkingSchedule;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface WorkingScheduleMapper {

    @Mapping(target = "id",ignore = true)
    WorkingSchedule toEntity(WorkingScheduleRequestDto workingScheduleRequestDto);

    WorkingScheduleResponseDto toResponse(WorkingSchedule workingSchedule);
}
