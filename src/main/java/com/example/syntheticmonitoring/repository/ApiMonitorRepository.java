package com.example.syntheticmonitoring.repository;

import com.example.syntheticmonitoring.entity.ApiMonitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface ApiMonitorRepository extends JpaRepository<ApiMonitor, UUID> {

    // Fetch monitor along with steps to avoid LazyInitializationException
    @Query("SELECT m FROM ApiMonitor m LEFT JOIN FETCH m.steps WHERE m.id = :id")
    Optional<ApiMonitor> findByIdWithSteps(@Param("id") UUID id);
}




//package com.example.syntheticmonitoring.repository;
//
//import com.example.syntheticmonitoring.entity.ApiMonitor;
//import org.springframework.data.jpa.repository.EntityGraph;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import java.util.Optional;
//import java.util.UUID;
//
//public interface ApiMonitorRepository extends JpaRepository<ApiMonitor, UUID> {
//
//    @EntityGraph(attributePaths = "steps") // fetch steps eagerly
//    Optional<ApiMonitor> findByIdWithSteps(UUID id);
//}
