package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.Patient;

import java.util.Optional;


public interface PatientRepository extends JpaRepository<Patient, Integer> { 
    Optional<Patient> findByEmail(String email);
    boolean existsByEmail(String email);
}
