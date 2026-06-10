package com.example.repository;

import com.example.model.Appointment;

import jakarta.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> { 
    List<Appointment> findByPatient_PatientId(int patientId);
    List<Appointment> findByDoctor_DoctorId(int doctorId);
    
    @Transactional
    void deleteByDoctor_DoctorId(int doctorId);
    
    @Transactional
    void deleteByPatient_PatientId(int patientId);

}