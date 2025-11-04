package com.ptp.pilot_project_back.services;

import com.ptp.pilot_project_back.dtos.JourneyCreateRequestDto;
import com.ptp.pilot_project_back.dtos.JourneyDetailResponseDto;
import com.ptp.pilot_project_back.dtos.JourneyListResponseDto;
import com.ptp.pilot_project_back.entites.Country;
import com.ptp.pilot_project_back.entites.Journey;
import com.ptp.pilot_project_back.repositories.CountryRepository;
import com.ptp.pilot_project_back.repositories.CurrencyRepository;
import com.ptp.pilot_project_back.repositories.JourneyRepository;
import com.ptp.pilot_project_back.repositories.PlaceRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class JourneyService {

    private final JourneyRepository journeyRepository;
    private final CountryRepository countryRepository;
    private final PlaceRepository placeRepository;
    private final CurrencyRepository currencyRepository;

    public JourneyService(JourneyRepository journeyRepository, CountryRepository countryRepository, PlaceRepository placeRepository, CurrencyRepository currencyRepository) {
        this.journeyRepository = journeyRepository;
        this.countryRepository = countryRepository;
        this.placeRepository = placeRepository;
        this.currencyRepository = currencyRepository;
    }

    @Transactional
    public JourneyListResponseDto createJourney(JourneyCreateRequestDto request) {

        validateJourneyDates(request.getFromDate(), request.getToDate());

        Country country = countryRepository.findById(request.getCountryId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "COUNTRY_NOT_FOUND"
                ));

        long days = ChronoUnit.DAYS.between(request.getFromDate(), request.getToDate()) + 1;
        long nights = ChronoUnit.DAYS.between(request.getFromDate(), request.getToDate());

        Journey journey = new Journey();
        journey.setName(request.getName());

        journey.setCountry(country);
        journey.setPlace(placeRepository.getReferenceById(request.getPlaceId()));
        journey.setCurrency(currencyRepository.getReferenceById(request.getCurrencyId()));

        journey.setFromDate(request.getFromDate());
        journey.setToDate(request.getToDate());
        journey.setDurationDays((int) days);
        journey.setDurationNights((int) nights);
        journey.setAmount(request.getAmount());
        journey.setStatus(request.getStatus());
        journey.setImageUrl(request.getImageUrl());

        Journey savedJourney = journeyRepository.save(journey);

        return mapToListResponse(savedJourney);
    }

    @Transactional()
    public List<JourneyListResponseDto> getAllJourneys() {

        List<Journey> journeys = journeyRepository.findAllByOrderByIdDesc();

        return journeys.stream()
                .map(this::mapToListResponse)
                .collect(Collectors.toList());
    }

    @Transactional()
    public JourneyDetailResponseDto getJourneyById(Long journeyId) {

        Journey journey = journeyRepository.findById(journeyId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "JOURNEY_NOT_FOUND"
                ));

        return mapToDetailResponse(journey);
    }

    @Transactional
    public JourneyDetailResponseDto updateJourney(Long journeyId, JourneyCreateRequestDto request) {
        Journey journey = journeyRepository.findById(journeyId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "JOURNEY_NOT_FOUND"
                ));

        if (request.getFromDate() != null && request.getToDate() != null) {
            validateJourneyDates(request.getFromDate(), request.getToDate());
        }

        if (request.getName() != null) journey.setName(request.getName());
        if (request.getStatus() != null) journey.setStatus(request.getStatus());
        if (request.getImageUrl() != null) journey.setImageUrl(request.getImageUrl());

        if (request.getCountryId() != null) {
            journey.setCountry(countryRepository.getReferenceById(request.getCountryId()));
        }
        if (request.getPlaceId() != null) {
            journey.setPlace(placeRepository.getReferenceById(request.getPlaceId()));
        }
        if (request.getCurrencyId() != null) {
            journey.setCurrency(currencyRepository.getReferenceById(request.getCurrencyId()));
        }

        LocalDate newFromDate = request.getFromDate() != null ? request.getFromDate() : journey.getFromDate();
        LocalDate newToDate = request.getToDate() != null ? request.getToDate() : journey.getToDate();

        journey.setFromDate(newFromDate);
        journey.setToDate(newToDate);

        long days = ChronoUnit.DAYS.between(newFromDate, newToDate) + 1;
        long nights = ChronoUnit.DAYS.between(newFromDate, newToDate);
        journey.setDurationDays((int) days);
        journey.setDurationNights((int) nights);

        if (request.getAmount() != null) journey.setAmount(request.getAmount());

        Journey updatedJourney = journeyRepository.save(journey);
        return mapToDetailResponse(updatedJourney);
    }

    @Transactional
    public void deleteJourneysByIds(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "IDS_LIST_EMPTY"
            );
        }
        journeyRepository.deleteAllById(ids);
    }

    private JourneyDetailResponseDto mapToDetailResponse(Journey journey) {
        JourneyDetailResponseDto dto = new JourneyDetailResponseDto();

        dto.setId(journey.getId());
        dto.setName(journey.getName());
        dto.setFromDate(journey.getFromDate());
        dto.setToDate(journey.getToDate());
        dto.setAmount(journey.getAmount());
        dto.setStatus(journey.getStatus());
        dto.setImageUrl(journey.getImageUrl());

        dto.setCountryId(journey.getCountry().getId());
        dto.setCountryName(journey.getCountry().getName());

        dto.setPlaceId(journey.getPlace().getId());
        dto.setPlaceName(journey.getPlace().getName());

        dto.setCurrencyId(journey.getCurrency().getId());
        dto.setCurrencyName(journey.getCurrency().getName());

        dto.setDurationDays(journey.getDurationDays());
        dto.setDurationNights(journey.getDurationNights());

        return dto;
    }

    private void validateJourneyDates(LocalDate fromDate, LocalDate toDate) {
        if (fromDate.isAfter(toDate)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "INVALID_DATE_RANGE"
            );
        }
    }

    private JourneyListResponseDto mapToListResponse(Journey journey) {
        JourneyListResponseDto dto = new JourneyListResponseDto();

        dto.setId(journey.getId());
        dto.setName(journey.getName());
        dto.setFromDate(journey.getFromDate());
        dto.setToDate(journey.getToDate());
        dto.setStatus(journey.getStatus());
        dto.setImageUrl(journey.getImageUrl());

        if (journey.getCountry() != null) {
            dto.setCountryName(journey.getCountry().getName());
        }
        if (journey.getPlace() != null) {
            dto.setPlaceName(journey.getPlace().getName());
        }

        return dto;
    }
}
