package com.example.demo.dao;
import java.time.LocalDate;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.constantsEnum.SlotType;
import com.example.demo.model.DoctorSchedule;

public interface DoctorScheduleRepository extends JpaRepository<DoctorSchedule,String>
{
    DoctorSchedule findByStaff_StaffIdAndDateAndSlotType(String staffId, LocalDate date, SlotType type);

    Optional<DoctorSchedule> findTopByOrderByScheduleIdDesc();
}