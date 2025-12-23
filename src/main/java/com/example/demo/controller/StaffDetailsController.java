package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.example.demo.dto.StaffDetailsRequestDto;
import com.example.demo.dto.StaffDetailsResponseDto;
import com.example.demo.dto.StaffUpdateRequestDto;
import com.example.demo.service.StaffDetailsService;

@RestController
@RequestMapping("/staff")
public class StaffDetailsController {

	@Autowired
	private final StaffDetailsService staffDetailsService;

	public StaffDetailsController(StaffDetailsService staffDetailsService) {
		this.staffDetailsService = staffDetailsService;
	}

	@PreAuthorize("hasRole('SUPERADMIN')")
	@PostMapping("/admin/adminRegisterStaff")
	public String adminRegisterStaff(@RequestBody StaffDetailsRequestDto staffDetailsRequestDto) {

		return staffDetailsService.adminRegisterStaff(staffDetailsRequestDto);

	}

	@PreAuthorize("hasRole('SUPERADMIN')")
	@PostMapping("/admin/adminResignStaff/{staffId}")
	public String adminResignStaff(@PathVariable String staffId) {
		return staffDetailsService.adminResignStaff(staffId);

	}

	@PreAuthorize("hasRole('SUPERADMIN')")
	@GetMapping("/admin/adminViewStaffDetailsById/{staffId}")
	public StaffDetailsResponseDto viewStaffDetailsById(@PathVariable String staffId) {
		return staffDetailsService.viewStaffDetailsById(staffId);
	}
	

	@GetMapping("/internal/ViewStaffDetailsById/{staffId}")
	public StaffDetailsResponseDto viewStaffDetailsInternal(@PathVariable String staffId) {
		return staffDetailsService.viewStaffDetailsById(staffId);
	}

	@PreAuthorize("hasRole('SUPERADMIN')")
	@GetMapping("/admin/adminViewAllStaffDetails")
	public List<StaffDetailsResponseDto> viewAllStaffDetails() {

		return staffDetailsService.viewAllStaffDetails();

	}

	@PreAuthorize("hasRole('SUPERADMIN')")
	@PutMapping("/admin/adminUpdateStaffDetails/{staffId}")
	public String adminUpdateStaffDetails(@PathVariable String staffId,
	        @RequestBody StaffUpdateRequestDto staffUpdateRequestDto) {

		return staffDetailsService.adminUpdateStaffDetails(staffId, staffUpdateRequestDto);

	}
	
	

}
