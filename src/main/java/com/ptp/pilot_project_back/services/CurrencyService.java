package com.ptp.pilot_project_back.services;

import com.ptp.pilot_project_back.dtos.CurrencyResponseDto;
import com.ptp.pilot_project_back.repositories.CurrencyRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CurrencyService {

    private final CurrencyRepository currencyRepository;

    public CurrencyService(CurrencyRepository currencyRepository) {
        this.currencyRepository = currencyRepository;
    }

    @Transactional()
    public List<CurrencyResponseDto> getAllCurrencies() {
        return currencyRepository.findAll().stream()
                .map(CurrencyResponseDto::new)
                .collect(Collectors.toList());
    }
}