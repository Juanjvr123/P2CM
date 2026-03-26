package com.example.demo.controller;

import com.example.demo.model.Airline;
import com.example.demo.repository.IAirlineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Timestamp;
import java.util.List;

@RestController
@RequestMapping("/airlines")
@RequiredArgsConstructor
public class AirlineController {

    private final IAirlineRepository airlineRepository;


    @GetMapping("/routes")
    public List<Airline> findAirlinesThatCoverExactTripBetweenAirports() {
        return airlineRepository.findDistinctByAirplanes_Flights_OriginAirport_NameAndAirplanes_Flights_DestinationAirport_Name("El Dorado", "JFK");
    }

    @GetMapping("/city")
    public List<Airline> findAirlinesThatInteractsWithACity() {
        return airlineRepository.findDistinctByAirplanes_Flights_OriginAirport_CityOrAirplanes_Flights_DestinationAirport_City("Bogota", "Bogota");
    }

    @GetMapping("/date")
    public List<Airline> findAirlinesArrivalsOnTimeRange() {

        return airlineRepository.findDistinctByAirplanes_Flights_ArrivalDateGreaterThanAndAirplanes_Flights_ArrivalDateLessThanAndAirplanes_Flights_DestinationAirport_Name(Timestamp.valueOf("2026-03-01 00:00:00"), Timestamp.valueOf("2026-03-11 23:59:59"), "El Dorado");
    }
}
