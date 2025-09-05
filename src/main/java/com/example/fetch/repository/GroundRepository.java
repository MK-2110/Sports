package com.example.fetch.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fetch.entity.Ground;

import java.util.List;

public interface GroundRepository extends JpaRepository<Ground, Long> {
    // Custom query method
    List<Ground> findByLocation(String location);
}
