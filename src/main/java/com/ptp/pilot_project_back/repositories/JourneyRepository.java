package com.ptp.pilot_project_back.repositories;

import com.ptp.pilot_project_back.entites.Journey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JourneyRepository extends JpaRepository<Journey, Long> {
    List<Journey> findAllByOrderByIdDesc();
}