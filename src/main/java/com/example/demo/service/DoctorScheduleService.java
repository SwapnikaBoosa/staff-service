package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import com.example.demo.constantsEnum.SlotType;
import com.example.demo.dto.DoctorScheduleRequestDto;
import com.example.demo.dto.DoctorScheduleResponseDto;

public interface DoctorScheduleService 
{
	public List<DoctorScheduleResponseDto> markDoctorUnvailable( String doctorId , List<DoctorScheduleRequestDto> requestDto);
	
	public boolean isDoctorAvailable(String staffId,LocalDate date , SlotType type);
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//	public DoctorScheduleResponseDto createSchedule(DoctorScheduleRequestDto dto);
//	
//	public List<DoctorScheduleResponseDto> getSchedulesByDoctorId(String doctorId);
//	
//	public DoctorScheduleResponseDto updateSchedule(DoctorScheduleRequestDto requestDto ,String scheduleId);
}
