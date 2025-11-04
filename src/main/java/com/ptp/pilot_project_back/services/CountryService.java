package com.ptp.pilot_project_back.services;

import com.ptp.pilot_project_back.dtos.CountryResponseDto;
import com.ptp.pilot_project_back.repositories.CountryRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CountryService {

    private final CountryRepository countryRepository;

    public CountryService(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    @Transactional()
    public List<CountryResponseDto> getAllCountries() {
        return countryRepository.findAll().stream()
                .map(CountryResponseDto::new)
                .collect(Collectors.toList());
    }
}
