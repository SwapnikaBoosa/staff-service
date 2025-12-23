package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.constantsEnum.SlotType;
import com.example.demo.dto.DoctorScheduleRequestDto;
import com.example.demo.dto.DoctorScheduleResponseDto;
import com.example.demo.service.DoctorScheduleService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;


@RequestMapping("/doctorSchedule")
@RestController
public class DoctorScheduleController 
{

	@Autowired
	DoctorScheduleService doctorScheduleService;

	@PreAuthorize("hasRole('DOCTOR') ")
	@PostMapping("/markUnAvailable/{doctorId}")
	public ResponseEntity<List<DoctorScheduleResponseDto>> markDoctorUnvailable(
			@PathVariable String doctorId ,
			@RequestBody List<DoctorScheduleRequestDto> requestDto)
	{
		List<DoctorScheduleResponseDto> markDoctorUnvailable = doctorScheduleService.markDoctorUnvailable(doctorId, requestDto);
		return ResponseEntity.ok(markDoctorUnvailable);
	}
	
	
	@PreAuthorize("hasAnyAuthority('ROLE_SUPERADMIN','ROLE_ADMIN','ROLE_DOCTOR','INTERNAL_SERVICE')")
	@GetMapping("/isDoctorAvailable/{staffId}/{date}/{type}")
	public ResponseEntity<Boolean >isDoctorAvailable(@PathVariable String staffId ,@PathVariable LocalDate date, @PathVariable SlotType type)
	{
		boolean doctorAvailable = doctorScheduleService.isDoctorAvailable(staffId, date, type);
		
		return ResponseEntity.ok(doctorAvailable);
	}
	
	
	
	
	
}
	
	
	
	
	
	
	
	
	
	
	
	
	
//	@PreAuthorize("hasRole('SUPERADMIN') or hasRole('ADMIN')")
//	@PostMapping("/create")
//	public ResponseEntity<DoctorScheduleResponseDto> createSchedule(@RequestBody DoctorScheduleRequestDto requestDto)
//	{
//		DoctorScheduleResponseDto doctorScheduleResponseDto = doctorScheduleService.createSchedule(requestDto);
//		return ResponseEntity.status(201).body(doctorScheduleResponseDto);
//		
//	}

	
	
	
	
//	//can be accessible by superadmin and admin
//	
//	@PreAuthorize("hasRole('SUPERADMIN') or hasRole('ADMIN')")
//	@GetMapping("/{doctorId}")
//	public ResponseEntity<List<DoctorScheduleResponseDto>> getSchedulesByDoctorId(@PathVariable String doctorId)
//	{
//		List<DoctorScheduleResponseDto> responses = doctorScheduleService.getSchedulesByDoctorId(doctorId);
//		
//		return ResponseEntity.ok(responses);
//	}
//	
//	//accessible by only doctor can see his own schedule only HE DOCTORID WILL TAKE FROM JWT PRINCIPLE
//	@PreAuthorize("hasRole('DOCTOR') ")
//	@GetMapping("/mySchedules")
//	public ResponseEntity<List<DoctorScheduleResponseDto>> getAllSchedulesForDoctor()
//	{
//		String doctorId = SecurityContextHolder.getContext().getAuthentication().getName();
//		List<DoctorScheduleResponseDto> responses = doctorScheduleService.getSchedulesByDoctorId(doctorId);
//		return ResponseEntity.ok(responses);
//	}
//	
//	// update schedule by doctor
//	
//	@PreAuthorize("hasRole('DOCTOR') ")
//	@PutMapping("/update/{scheduleId}")
//	public ResponseEntity<DoctorScheduleResponseDto> updateSchedule(@RequestBody DoctorScheduleRequestDto requestDto , @PathVariable("scheduleId") String scheduleId)
//	{
//		DoctorScheduleResponseDto responses = doctorScheduleService.updateSchedule(requestDto, scheduleId);
//		
//		return ResponseEntity.ok(responses);
//	}
//	
//	//delete schedule by doctor
//	
//	public ResponseEntity<DoctorScheduleResponseDto> deleteSchedule(@PathVariable("scheduleId") String scheduleId)
//	{
//		return null;
//		
//	}
	
	
	
	
	
	
	
	
	

