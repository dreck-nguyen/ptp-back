package com.ptp.pilot_project_back.repositories;

import com.ptp.pilot_project_back.entites.Place;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlaceRepository extends JpaRepository<Place, Long> {
    List<Place> findAllByCountryId(Long countryId);
}