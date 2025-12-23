package com.example.demo.service;

import java.time.LocalDate;
import java.util.ArrayList;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.demo.constantsEnum.AvailabilityStatus;

import com.example.demo.constantsEnum.SlotType;
import com.example.demo.dao.DoctorScheduleRepository;
import com.example.demo.dao.StaffDetailsRepository;
import com.example.demo.dto.DoctorScheduleRequestDto;
import com.example.demo.dto.DoctorScheduleResponseDto;
import com.example.demo.mapper.DoctorScheduleMapper;
import com.example.demo.model.DoctorSchedule;
import com.example.demo.model.StaffDetails;
import com.example.demo.utility.DoctorScheduleIdGenerator;

import jakarta.persistence.EntityNotFoundException;

@Service
public class DoctorScheduleServiceImpl implements DoctorScheduleService
{
	
	@Autowired
	DoctorScheduleRepository doctorScheduleRepository;
	
	
	@Autowired
	StaffDetailsRepository staffDetailsRepository;
	
	
	@Autowired
	DoctorScheduleIdGenerator doctorScheduleIdGenerator ;
	
	public List<DoctorScheduleResponseDto> markDoctorUnvailable( 
			String doctorId , 
			List<DoctorScheduleRequestDto> requestDto)
	{
		//staffid present in db or not?
		
       StaffDetails staffDetailsFromDb = staffDetailsRepository.findByStaffId(doctorId);
    		   
       if(staffDetailsFromDb==null)
       {
    	   throw new EntityNotFoundException("No doctor with id "+doctorId+" found!!");
       }
    		   
		
		String contextHolderId = SecurityContextHolder.getContext().getAuthentication().getName();
		
		if(!contextHolderId.equals(doctorId))
		{
			throw new AccessDeniedException("you cant edit another doctors schedule");
		}
		
		
		List<DoctorSchedule> doctorUnavailableList =new ArrayList<>();
		
		List<DoctorScheduleResponseDto> doctorUnavailableListDto =new ArrayList<>();
		
		String lastId=doctorScheduleRepository.findTopByOrderByScheduleIdDesc()
                .map(DoctorSchedule::getScheduleId)
                .orElse(null);

		for(DoctorScheduleRequestDto eachDto:requestDto)
		{
			DoctorSchedule eachEntity = DoctorScheduleMapper.toEntity(eachDto);
		
			eachEntity.setStaff(staffDetailsFromDb);
			eachEntity.setStatus(AvailabilityStatus.UNAVAILABLE);
			
			if(!validateUnAvailableDate(eachEntity.getDate()))
			{
				throw new IllegalArgumentException("invalid date selected: " + eachEntity.getDate());
			}
			 
			String newId=doctorScheduleIdGenerator.nextId(lastId);
			
			eachEntity.setScheduleId(newId);
			lastId = newId;
			
			
			
			doctorUnavailableList.add(eachEntity);
			
			
			doctorScheduleRepository.save(eachEntity);
		
			DoctorScheduleResponseDto responseDto = DoctorScheduleMapper.toDto(eachEntity);
			
			responseDto.setStaffId(staffDetailsFromDb.getStaffId());
			
			
			responseDto.setDoctorName(staffDetailsFromDb.getFirstName() + " " + staffDetailsFromDb.getLastName());
			
			responseDto.setStatus(AvailabilityStatus.UNAVAILABLE);
			
			doctorUnavailableListDto.add(responseDto);
			
				
		}
		
		
		return doctorUnavailableListDto;
		
	}
	
	
	public boolean validateUnAvailableDate(LocalDate date)
	{
		System.out.println(!date.isBefore(LocalDate.now()));
	 return !date.isBefore(LocalDate.now());
	}
	
	
	@Override
	public boolean isDoctorAvailable(String staffId,LocalDate date , SlotType type)
	{
		StaffDetails staff = staffDetailsRepository.findByStaffId(staffId);
		if(staff==null)
		{
			throw new EntityNotFoundException("No staff found with id:"+staffId);
		}
		
		System.out.println("staff  details:"+staff);
		
		DoctorSchedule doctorSchedule = doctorScheduleRepository.findByStaff_StaffIdAndDateAndSlotType(staffId, date, type);
		
		System.out.println("doctorSchedule:"+doctorSchedule);
		if(doctorSchedule ==null)
		{
			return true;
		}
		else
		{
			return false;
		}
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

//	@Override
//	public DoctorScheduleResponseDto createSchedule(DoctorScheduleRequestDto dto)
//	{
//		
//		DoctorSchedule doctorSchedule = DoctorScheduleMapper.toEntity(dto);
//		
//		String lastId=doctorScheduleRepository.findTopByOrderByScheduleIdDesc()
//				                              .map(DoctorSchedule::getScheduleId)
//				                              .orElse(null);
//		
//		
//		String newId=doctorScheduleIdGenerator.nextId(lastId);
//		doctorSchedule.setScheduleId(newId);
//		doctorScheduleRepository.save(doctorSchedule);
//		
//		
//		DoctorScheduleResponseDto doctorScheduleResponseDto = DoctorScheduleMapper.toDto(doctorSchedule);
//		
//		return doctorScheduleResponseDto;
//			
//	}
//	
//	@Override
//	public List<DoctorScheduleResponseDto> getSchedulesByDoctorId(String doctorId)
//	{
//		List<DoctorSchedule> doctorSchedulesListFromDb = doctorScheduleRepository.findByDoctorId(doctorId);
//		
//		List<DoctorScheduleResponseDto> scheduleDto =new ArrayList<>();
//		for(DoctorSchedule eachSchedule :doctorSchedulesListFromDb)
//		{
//			DoctorScheduleResponseDto dto = DoctorScheduleMapper.toDto(eachSchedule);
//			
//			scheduleDto.add(dto);
//			
//		}
//		
//		return scheduleDto;
//		
//		
//	}
//	
//	@Override
//	public DoctorScheduleResponseDto updateSchedule(DoctorScheduleRequestDto requestDto ,String scheduleId) 
//	{
//		DoctorSchedule schedule = doctorScheduleRepository.findByScheduleId(scheduleId);
//		
//		
//		schedule.setUnavailableDate(requestDto.getUnavailableDate());
//		
//		schedule.setStartTime(requestDto.getStartTime());
//		
//		schedule.setEndTime(requestDto.getEndTime());
//		
//		schedule.setReason(requestDto.getReason());
//		
//		doctorScheduleRepository.save(schedule);
//		
//		DoctorScheduleResponseDto responseDto = DoctorScheduleMapper.toDto(schedule);
//		return responseDto;
//		
//		
//	}
//	
	
	
	
	
}
