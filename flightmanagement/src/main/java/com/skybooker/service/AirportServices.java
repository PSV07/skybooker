package com.skybooker.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.skybooker.entity.Airport;
import com.skybooker.repository.AirportRepository;

@Service
public class AirportServices {

	private final AirportRepository airportRepository;

	public AirportServices(AirportRepository airportRepository) {
		this.airportRepository = airportRepository;
	}
	
	public Airport saveAirport(Airport airport) {
		 return airportRepository.save(airport);
	}
	
	public List<Airport> getAllAirports() {
        return airportRepository.findAll();
    }
}
