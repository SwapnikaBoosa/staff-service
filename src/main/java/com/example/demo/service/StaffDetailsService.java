package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.DoctorScheduleRequestDto;
import com.example.demo.dto.DoctorScheduleResponseDto;
import com.example.demo.dto.StaffDetailsRequestDto;
import com.example.demo.dto.StaffDetailsResponseDto;
import com.example.demo.dto.StaffUpdateRequestDto;

public interface StaffDetailsService {

    public String adminRegisterStaff(StaffDetailsRequestDto staffDetailsRequestDto);

    public String adminResignStaff(String staffId);

    public StaffDetailsResponseDto viewStaffDetailsById(String staffId);

    public List<StaffDetailsResponseDto> viewAllStaffDetails();

    public String adminUpdateStaffDetails(String staffId, StaffUpdateRequestDto staffUpdateRequestDto);
    
    
}
