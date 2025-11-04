package com.ptp.pilot_project_back.repositories;

import com.ptp.pilot_project_back.entites.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CountryRepository extends JpaRepository<Country, Long> {
}
