package com.skybooker.controller;

import org.springframework.web.bind.annotation.*;
import com.skybooker.entity.Airport;
import com.skybooker.service.AirportServices;
import java.util.List;

@RestController
@RequestMapping("/api/airports")
public class AirportController {

	private final AirportServices airportService;

    public AirportController(AirportServices airportService) {
        this.airportService = airportService;
    }

    @PostMapping
    public Airport saveAirport(
            @RequestBody Airport airport) {

        return airportService.saveAirport(airport);
    }

    @GetMapping
    public List<Airport> getAllAirports() {
        return airportService.getAllAirports();
    }
}
