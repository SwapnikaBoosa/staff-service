package com.example.demo.model;

import java.time.LocalDate;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data // getters,setters,toString
@Entity
public class StaffDetails {
    @Id
    private String staffId;

    private String firstName;

    private String lastName;

    private String phoneNumber;

    private String email;

    private String role;

    private String specialization;

    private String gender;

    @Embedded
    private StaffAddress address;

    private LocalDate dateOfJoining;

    private int experienceInYears;

    private String aadhar;

    private boolean canLogin;

    private boolean isActive;

}
