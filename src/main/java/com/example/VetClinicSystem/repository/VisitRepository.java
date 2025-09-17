package com.example.VetClinicSystem.repository;

import com.example.VetClinicSystem.entity.Visit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VisitRepository extends JpaRepository<Visit,Long> {
}
