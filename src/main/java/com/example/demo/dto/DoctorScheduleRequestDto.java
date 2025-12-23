package com.example.demo.dto;

import java.time.LocalDate;

import com.example.demo.constantsEnum.SlotType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorScheduleRequestDto 
{

    private String doctorId;
	
	private LocalDate date;
	
	private SlotType slotType;
	
	private String reason;
	

}
