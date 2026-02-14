package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Flight;
import com.nt.repository.IFlightRepository;

@Service
public class FlightServiceImpl implements IFlightService {

	@Autowired
	private IFlightRepository repo;

	@Override
	public String registerFlight(Flight flight) {
		
		Flight register = repo.save(flight);
		return "Flight Details saved with id :: " + register.getFId();
	}

	@Override
	public String registerListOfFlights(List<Flight> list) {
		repo.saveAll(list);
		return list.size() + "  registered successfully";
	}

	@Override
	public List<Flight> showFlightsDetail() {
		List<Flight> find = repo.findAll();
		return find;
	}

	@Override
	public Flight findFlightDetailsById(Integer id) {
		Optional<Flight> opt = repo.findById(id);
		if(opt.isPresent()) {
			Flight flight = opt.get();
			return flight;
		}
		else {
		throw new IllegalArgumentException("id not found :: " + id);
		}
	}

	@Override
	public String updateFlightDetails(Integer id, String fName) {
		Optional<Flight> opt = repo.findById(id);
		if(opt.isPresent()) {
			Flight flight = opt.get();
			flight.setFName(fName);
			Flight f = repo.save(flight);
			return "updated successfully :: "+f.getFId();
		}
		else {
			throw new IllegalArgumentException("id not found  :: "+id);
		}
	}

	@Override
	public String deleteFlightDetailsById(Integer id) {
		Flight flight = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Flght id not found :: " + id));
		repo.delete(flight);
		return "Flight deleted successfully with id value is :: " + id;
	}

}
