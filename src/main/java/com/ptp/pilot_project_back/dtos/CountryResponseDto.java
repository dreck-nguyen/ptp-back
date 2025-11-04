package com.ptp.pilot_project_back.dtos;

import com.ptp.pilot_project_back.entites.Country;

public class CountryResponseDto {
    private Long id;
    private String name;

    public CountryResponseDto(Country country) {
        this.id = country.getId();
        this.name = country.getName();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
