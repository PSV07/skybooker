package com.skybooker.dto;

public class OccupancyReportDTO {
	
	private String flightNumber;
	private Integer totalSeats;
	private Integer availableSeats;
	private Double occupancyPercentage;
	public String getFlightNumber() {
		return flightNumber;
	}
	public void setFlightNumber(String flightNumber) {
		this.flightNumber = flightNumber;
	}
	public Integer getTotalSeats() {
		return totalSeats;
	}
	public void setTotalSeats(Integer totalSeats) {
		this.totalSeats = totalSeats;
	}
	public Integer getAvailableSeats() {
		return availableSeats;
	}
	public void setAvailableSeats(Integer availableSeats) {
		this.availableSeats = availableSeats;
	}
	public Double getOccupancyPercentage() {
		return occupancyPercentage;
	}
	public void setOccupancyPercentage(Double occupancyPercentage) {
		this.occupancyPercentage = occupancyPercentage;
	}
	public OccupancyReportDTO(String flightNumber, Integer totalSeats, Integer availableSeats,
			Double occupancyPercentage) {
		
		this.flightNumber = flightNumber;
		this.totalSeats = totalSeats;
		this.availableSeats = availableSeats;
		this.occupancyPercentage = occupancyPercentage;
	}
	
	
}
