package com.ptp.pilot_project_back.controllers;

import com.ptp.pilot_project_back.dtos.CountryResponseDto;
import com.ptp.pilot_project_back.services.CountryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("/api/v1/country")
public class CountryController {
    private final CountryService countryService;

    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }
    @GetMapping("/countries")
    public List<CountryResponseDto> getCountries() {
        return countryService.getAllCountries();
    }
}
