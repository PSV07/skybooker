package com.skybooker.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.skybooker.entity.Flight;
import com.skybooker.repository.FlightRepository;

@Service
public class FlightService {
		private FlightRepository flightRepository;

		public FlightService(FlightRepository flightRepository) {
			this.flightRepository = flightRepository;
		}
		
		public Flight saveFlight(Flight flight) {
	        return flightRepository.save(flight);
	    }
		
		public List<Flight> getAllFlights() {
			return flightRepository.findAll();
		}
		
		public List<Flight> searchFlights(
	            Integer sourceAirportId,
	            Integer destinationAirportId) {

	        return flightRepository
	                .findBySourceAirport_AirportIdAndDestinationAirport_AirportId(
	                        sourceAirportId,
	                        destinationAirportId
	                );
	    }
}
