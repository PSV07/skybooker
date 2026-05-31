package com.skybooker.dto;

import java.math.BigDecimal;

public class FlightRevenueDTO {
	
	private String flightNumber;
	
	private BigDecimal revenue;

	public String getFlightNumber() {
		return flightNumber;
	}

	public void setFlightNumber(String flightNumber) {
		this.flightNumber = flightNumber;
	}

	public BigDecimal getRevenue() {
		return revenue;
	}

	public void setRevenue(BigDecimal revenue) {
		this.revenue = revenue;
	}

	
	
	public FlightRevenueDTO(String flightNumber, BigDecimal revenue) {
		this.flightNumber = flightNumber;
		this.revenue = revenue;
	}
	
	
}
