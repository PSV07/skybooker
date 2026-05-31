package com.skybooker.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.skybooker.entity.Flight;

public interface FlightRepository
			extends JpaRepository<Flight, Integer>
{
	List<Flight> findBySourceAirport_AirportIdAndDestinationAirport_AirportId(
            Integer sourceAirportId,
            Integer destinationAirportId
    );
}
