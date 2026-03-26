package com.example.demo.repository;

import com.example.demo.model.Airport;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IAirportRepository extends JpaRepository<Airport, Long> {
    List<Airport> findDistinctByArrivingFlights_OriginAirport_Name(String name);

    List<Airport> findFirst5ByArrivingFlights_ArrivalDateGreaterThanAndArrivingFlights_ArrivalDateLessThanOrderByArrivingFlights_EstimatedPassengersDesc(Timestamp tiempoInicial, Timestamp tiempoFinal);
}
