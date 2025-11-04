package com.ptp.pilot_project_back.services;

import com.ptp.pilot_project_back.dtos.PlaceResponseDto;
import com.ptp.pilot_project_back.repositories.PlaceRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PlaceService {

    private final PlaceRepository placeRepository;

    public PlaceService(PlaceRepository placeRepository) {
        this.placeRepository = placeRepository;
    }


    @Transactional()
    public List<PlaceResponseDto> getAllPlaces() {
        return placeRepository.findAll().stream()
                .map(PlaceResponseDto::new)
                .collect(Collectors.toList());
    }


    @Transactional()
    public List<PlaceResponseDto> getPlacesByCountryId(Long countryId) {
        return placeRepository.findAllByCountryId(countryId).stream()
                .map(PlaceResponseDto::new)
                .collect(Collectors.toList());
    }
}