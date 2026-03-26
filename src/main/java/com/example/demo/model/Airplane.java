package com.example.demo.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@Entity(name = "airplanes")
@NoArgsConstructor
public class Airplane {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String model;

    @Column(name = "registration_number")
    private String registrationNumber;

    @Column(name = "seat_capacity")
    private Integer seatCapacity;

    @OneToMany(mappedBy = "airplane")
    @JsonIgnore
    @ToString.Exclude
    private List<Flight> flights;

    @ManyToOne
    @JoinColumn(name = "airline_id", nullable = false)
    @JsonIgnore
    @ToString.Exclude
    private Airline airline;
}
