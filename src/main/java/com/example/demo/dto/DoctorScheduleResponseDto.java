package com.example.demo.dto;

import java.time.LocalDate;

import com.example.demo.constantsEnum.AvailabilityStatus;

import com.example.demo.constantsEnum.SlotType;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorScheduleResponseDto 
{
	private String scheduleId;
	
    private String staffId;
    
    private String doctorName;
	
	private LocalDate date;
	
	private SlotType slotType;
	
	private String reason;
	
	private AvailabilityStatus status;
   
}
