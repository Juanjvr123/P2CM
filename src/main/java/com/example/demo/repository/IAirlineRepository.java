package com.example.demo.repository;

import com.example.demo.model.Airline;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IAirlineRepository extends JpaRepository<Airline, Long> {
    List<Airline> findDistinctByAirplanes_Flights_OriginAirport_NameAndAirplanes_Flights_DestinationAirport_Name(String origin, String destination);
    
    List<Airline> findDistinctByAirplanes_Flights_OriginAirport_CityOrAirplanes_Flights_DestinationAirport_City(String name1, String name2);

    List<Airline> findDistinctByAirplanes_Flights_ArrivalDateGreaterThanAndAirplanes_Flights_ArrivalDateLessThanAndAirplanes_Flights_DestinationAirport_Name(Timestamp initialTime,Timestamp finalTime, String name);
}
