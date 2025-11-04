package com.ptp.pilot_project_back.controllers;

import com.ptp.pilot_project_back.dtos.CurrencyResponseDto;
import com.ptp.pilot_project_back.services.CurrencyService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/currency")
public class CurrencyController {
    private final CurrencyService currencyService;

    public CurrencyController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }
    @GetMapping("/currencies")
    public List<CurrencyResponseDto> getCurrencies() {
        return currencyService.getAllCurrencies();
    }
}
