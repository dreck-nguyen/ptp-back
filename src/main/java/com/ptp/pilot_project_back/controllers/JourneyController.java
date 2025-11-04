package com.ptp.pilot_project_back.controllers;

import com.ptp.pilot_project_back.dtos.JourneyCreateRequestDto;
import com.ptp.pilot_project_back.dtos.JourneyDetailResponseDto;
import com.ptp.pilot_project_back.dtos.JourneyListResponseDto;
import com.ptp.pilot_project_back.services.JourneyService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/journey")
public class JourneyController {

    private final JourneyService journeyService;

    public JourneyController(JourneyService journeyService) {
        this.journeyService = journeyService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JourneyListResponseDto createJourney(@Valid @RequestBody JourneyCreateRequestDto request) {
        return journeyService.createJourney(request);
    }

    @GetMapping("/journeys")
    public List<JourneyListResponseDto> getJourneys() {
        return journeyService.getAllJourneys();
    }
    @GetMapping
    public JourneyDetailResponseDto getJourneyById(@RequestParam Long journeyId) {
            return journeyService.getJourneyById(journeyId);
    }

    // Endpoint: PUT /api/v1/journeys/{id}
    @PutMapping("/{id}")
    public JourneyDetailResponseDto updateJourney(@PathVariable Long id, @RequestBody JourneyCreateRequestDto request) {
        return journeyService.updateJourney(id, request);
    }

    // Endpoint: DELETE /api/v1/journeys/{id}
    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteJourneysByParam(@RequestParam List<Long> ids) {
        journeyService.deleteJourneysByIds(ids);
    }

}