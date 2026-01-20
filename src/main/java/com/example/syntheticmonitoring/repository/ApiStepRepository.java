package com.example.syntheticmonitoring.repository;

import com.example.syntheticmonitoring.entity.ApiStep;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ApiStepRepository extends JpaRepository<ApiStep, UUID> {
}
