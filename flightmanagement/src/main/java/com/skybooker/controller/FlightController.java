package com.skybooker.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skybooker.entity.Flight;
import com.skybooker.service.FlightService;

@RestController
@RequestMapping("/api/flights")
public class FlightController {

	private final FlightService flightService;

	public FlightController(FlightService flightService) {
		this.flightService = flightService;
	}
	
	@PostMapping
	public Flight saveFlight(
			@RequestBody Flight flight) {
		return flightService.saveFlight(flight);
	}
	
	@GetMapping
	public List<Flight> getAllFlights(){
		return flightService.getAllFlights();
	}
}
