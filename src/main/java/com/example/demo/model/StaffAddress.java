package com.example.demo.model;

import jakarta.persistence.Embeddable;

import lombok.AllArgsConstructor;

import lombok.Data;

import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Embeddable
public class StaffAddress {
    private String streetName;

    private String cityName;

    private String stateName;

    private long pinCode;

    private String country;

}
