package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dao.StaffDetailsRepository;
import com.example.demo.dto.StaffDetailsRequestDto;
import com.example.demo.dto.StaffDetailsResponseDto;
import com.example.demo.dto.StaffUpdateRequestDto;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.StaffDetails;
import com.example.demo.security.JwtService;

import jakarta.transaction.Transactional;

@Service
public class StaffDetailsServiceImpl implements StaffDetailsService {

    @Autowired
    private final StaffDetailsRepository staffDetailsRepository;

    @Autowired
    private final JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public StaffDetailsServiceImpl(StaffDetailsRepository staffDetailsRepository, JwtService jwtService) {
        this.staffDetailsRepository = staffDetailsRepository;
        this.jwtService = jwtService;
    }

   
    @Transactional
    @Override
    public String adminRegisterStaff(StaffDetailsRequestDto staffDetailsRequestDto) {

        StaffDetails staffDetails = new StaffDetails();

        // copy from reqDto to staffDetails obj
        BeanUtils.copyProperties(staffDetailsRequestDto, staffDetails);

        // set staffId randomly and saved to object using setters
        String randomStaffId = generateRandomStaffId();
        staffDetails.setStaffId(randomStaffId);
        System.out.println("Active value in entity before save: " + staffDetails.isActive());
       
        
        // saved to db
        staffDetailsRepository.save(staffDetails);
        
        System.out.println("Active value in DTO: " + staffDetailsRequestDto.isActive());

        return "Staff details entered Successfully!!";
    }

    public String generateRandomStaffId() {
        String startId = "FLM";
        Random random = new Random();

        // random.nextInt(max-min+1)-1
        // max-99999-10000=89999-1=90000-1=(0 to 89000)range
        // random.nextInt(90000)=0to89000
        // so 10000+89000=99000->5 digts
        int randomNumber = 10000 + random.nextInt(90000);
        return "FLM" + randomNumber;

    }

    @Transactional
    @Override
    public String adminResignStaff(String staffId) {
        StaffDetails staffDetailsFromDb = staffDetailsRepository.findByStaffId(staffId);

        if (staffDetailsFromDb != null) {
            if (staffDetailsFromDb.isActive() == false) {
                return staffDetailsFromDb.getFirstName() + " " + staffDetailsFromDb.getLastName() + "("
                        + staffDetailsFromDb.getStaffId() + ")" + "Resigned Already!!";
            }

            staffDetailsFromDb.setActive(false);

            return "Resigned " + staffDetailsFromDb.getFirstName() + " " + staffDetailsFromDb.getLastName() + "("
                    + staffDetailsFromDb.getStaffId() + ")" + "successfully!!";
        } else {
            return "invalid StaffId (" + staffId + ")";
        }

    }

    @Transactional
    @Override
    public StaffDetailsResponseDto viewStaffDetailsById(String staffId) {
        StaffDetails staffDetailsFromDb = staffDetailsRepository.findByStaffId(staffId);

        if(staffDetailsFromDb==null)
        {
        	throw new ResourceNotFoundException("No such Doctor with id :"+staffId+" found ");
        }
        
        // change entity obj to dto

        StaffDetailsResponseDto staffDetailsResponseDto = new StaffDetailsResponseDto();
        BeanUtils.copyProperties(staffDetailsFromDb, staffDetailsResponseDto);

        
        
        
        
        return staffDetailsResponseDto;

    }

    public List<StaffDetailsResponseDto> viewAllStaffDetails() {
        List<StaffDetails> staffList = staffDetailsRepository.findAll();

        if (staffList == null || staffList.isEmpty()) {
            throw new RuntimeException("No Staff Details Found!!");
        }

        List<StaffDetailsResponseDto> staffResponseList = new ArrayList<>();

        for (StaffDetails eachStaffDetails : staffList) {
            StaffDetailsResponseDto staffDetailsResponseDto = new StaffDetailsResponseDto();

            BeanUtils.copyProperties(eachStaffDetails, staffDetailsResponseDto);

           staffResponseList.add(staffDetailsResponseDto);
        }
        return staffResponseList;

    }

    public String adminUpdateStaffDetails(String staffId, StaffUpdateRequestDto staffUpdateRequestDto) {
        StaffDetails staffDetailsFromDb = staffDetailsRepository.findByStaffId(staffId);

        if (staffDetailsFromDb == null) {
            throw new RuntimeException("Staff not found with Id:" + staffId);
        }

        BeanUtils.copyProperties(staffUpdateRequestDto, staffDetailsFromDb);

        staffDetailsRepository.save(staffDetailsFromDb);

        return "Updated staff details successfully!!";

    }

}
