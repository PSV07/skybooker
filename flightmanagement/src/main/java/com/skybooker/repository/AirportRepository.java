package com.skybooker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.skybooker.entity.Airport;

public interface AirportRepository
extends JpaRepository<Airport, Integer> {

}
