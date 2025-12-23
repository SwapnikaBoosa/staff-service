package com.example.demo.mapper;


import com.example.demo.dto.DoctorScheduleRequestDto;
import com.example.demo.dto.DoctorScheduleResponseDto;
import com.example.demo.model.DoctorSchedule;
import com.example.demo.model.StaffDetails;


public class DoctorScheduleMapper 
{
	// Convert Request DTO to Entity
	public static DoctorSchedule toEntity(DoctorScheduleRequestDto dto)
	{
		if(dto==null)
		{
			return null;
		}
		
		 DoctorSchedule.DoctorScheduleBuilder builder = DoctorSchedule.builder();
		
		if(dto.getDoctorId()!=null && !dto.getDoctorId().isBlank())
		{
			 StaffDetails staff=new StaffDetails();
			 staff.setStaffId(dto.getDoctorId());
			 builder.staff(staff);
			 
		}
		
		
		
		return DoctorSchedule.builder()
				.date(dto.getDate())
				.slotType(dto.getSlotType())
                .reason(dto.getReason())
                .build();
				
		
	}
	
	//convert Entity to Response DTO
	public static DoctorScheduleResponseDto toDto(DoctorSchedule schedule)
	{
	if(schedule==null)
	{
		return null;
	}

	return DoctorScheduleResponseDto.builder()

			.scheduleId(schedule.getScheduleId())
			.staffId(schedule.getStaff().getStaffId())
			.doctorName(schedule.getStaff().getFirstName())
            .date(schedule.getDate())
            .slotType(schedule.getSlotType())
            .reason(schedule.getReason())
            .status(schedule.getStatus())
            .build();
     }
}
