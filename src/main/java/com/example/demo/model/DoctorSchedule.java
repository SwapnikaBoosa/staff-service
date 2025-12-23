package com.example.demo.model;

import java.time.LocalDate;


import com.example.demo.constantsEnum.AvailabilityStatus;

import com.example.demo.constantsEnum.SlotType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class DoctorSchedule 
{
	@Id
	private String scheduleId;
	
	@ManyToOne
	@JoinColumn(name="staffId",nullable=false)
	private StaffDetails staff;
	
	private LocalDate date;
	
	@Enumerated(EnumType.STRING)
	private SlotType slotType;
	
	private String reason;
	
	@Enumerated(EnumType.STRING)
	private AvailabilityStatus status;
	
	

}
