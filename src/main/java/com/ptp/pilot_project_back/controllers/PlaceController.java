package com.ptp.pilot_project_back.controllers;

import com.ptp.pilot_project_back.dtos.PlaceResponseDto;
import com.ptp.pilot_project_back.services.PlaceService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/place")
public class PlaceController {

    private final PlaceService placeService;

    public PlaceController(PlaceService placeService) {
        this.placeService = placeService;
    }

    // Endpoint: GET /api/v1/place
    @GetMapping()
    public List<PlaceResponseDto> getPlaces(@RequestParam(required = false) Long countryId) {
        if (countryId != null) {
            return placeService.getPlacesByCountryId(countryId);
        }
        return placeService.getAllPlaces();
    }
}