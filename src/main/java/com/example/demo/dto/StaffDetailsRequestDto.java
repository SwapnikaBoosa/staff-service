package com.example.demo.dto;

import java.time.LocalDate;

import com.example.demo.model.StaffAddress;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StaffDetailsRequestDto {
    private String firstName;

    private String lastName;

    private String phoneNumber;

    private String email;

    private String password;

    private String role;

    private String specialization;

    private String gender;

    private StaffAddress address;

    private LocalDate dateOfJoining;

    private int experienceInYears;

    private String aadhar;

    private boolean canLogin;

    @Column(name = "is_active")
    private boolean isActive;

}
