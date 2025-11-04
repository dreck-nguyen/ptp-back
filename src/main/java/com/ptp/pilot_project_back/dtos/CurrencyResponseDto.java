package com.ptp.pilot_project_back.dtos;

import com.ptp.pilot_project_back.entites.Currency;

public class CurrencyResponseDto {
    private Long id;
    private String name;

    public CurrencyResponseDto(Currency currency) {
        this.id = currency.getId();
        this.name = currency.getName();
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
