package com.nt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.Flight;

public interface IFlightRepository extends JpaRepository<Flight, Integer> {

}
