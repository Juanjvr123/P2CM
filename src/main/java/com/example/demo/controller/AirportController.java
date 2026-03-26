package com.example.demo.controller;

import com.example.demo.model.Airport;
import com.example.demo.repository.IAirportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Timestamp;
import java.util.List;

@RestController
@RequestMapping("/airports")
@RequiredArgsConstructor
public class AirportController {

    private final IAirportRepository airportRepository;

    @GetMapping("/name")
    public List<Airport> findAirportsAndName() {
        return airportRepository.findDistinctByArrivingFlights_OriginAirport_Name("El Dorado");
    }

    @GetMapping("/top")
    public List<Airport> findTop5() {
        return airportRepository.findFirst5ByArrivingFlights_ArrivalDateGreaterThanAndArrivingFlights_ArrivalDateLessThanOrderByArrivingFlights_EstimatedPassengersDesc(Timestamp.valueOf("2025-03-30 00:00:00"), Timestamp.valueOf("2026-03-20 23:59:59"));
    }
}
