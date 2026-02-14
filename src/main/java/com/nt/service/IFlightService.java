package com.nt.service;

import java.util.List;

import com.nt.entity.Flight;

public interface IFlightService {
	
	public String registerFlight(Flight flight);
	
	public String registerListOfFlights(List<Flight> list);
	
	public List<Flight> showFlightsDetail();
	
	public Flight findFlightDetailsById(Integer id);
	
	public String updateFlightDetails(Integer id, String fName);
	
	public String deleteFlightDetailsById(Integer id);
}
