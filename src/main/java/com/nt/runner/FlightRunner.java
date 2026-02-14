package com.nt.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.Flight;
import com.nt.service.IFlightService;

@Component
public class FlightRunner implements CommandLineRunner {
	
	@Autowired
	private IFlightService service;
	
	
	@Override
	public void run(String... args) throws Exception {
		
//		List<Flight> flights = List.of(
//                new Flight("Delhi Express", "DE101", "Air India", 5500.0, 180),
//                new Flight("Mumbai Sky", "MS202", "IndiGo", 4200.0, 150),
//                new Flight("Chennai Connect", "CC303", "SpiceJet", 3900.0, 160)
//        );
//		
//		String msg = service.registerListOfFlights(flights);
//		
//		System.out.println(msg);
		
		
		
//		List<Flight> listFlight = service.showFlightsDetail();
//		listFlight.forEach(System.out::println);
		
//		Flight msg = service.findFlightDetailsById(3);
//		System.out.println(msg);
		
//		String msg = service.updateFlightDetails(3, "mumbai-Express");
//		System.out.println(msg);
		
		
		String msg = service.deleteFlightDetailsById(3);
		System.out.println(msg);
		
		
	}

	

}
