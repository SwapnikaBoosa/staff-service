package com.example.demo.dto;

import com.example.demo.model.StaffAddress;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StaffUpdateRequestDto {

    private String firstName;

    private String lastName;

    private String phoneNumber;

    private String email;

    private String role;

    private String specialization;

    private StaffAddress address;

    private int experienceInYears;

    private boolean canLogin;

    private boolean isActive;

}
