package com.example.demo.dto;

import java.time.LocalDate;

import com.example.demo.model.StaffAddress;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class StaffDetailsResponseDto {

    private String staffId;

    private String firstName;

    private String lastName;

    private String phoneNumber;

    private String email;

    private String role;

    private String specialization;

    private String gender;

    private StaffAddress address;

    private LocalDate dateOfJoining;

    private int experienceInYears;

    private String aadhar;

    private boolean canLogin;

    private boolean isActive;

}
