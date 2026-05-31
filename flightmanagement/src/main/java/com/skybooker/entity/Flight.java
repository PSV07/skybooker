package com.skybooker.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "FLIGHTS")
public class Flight {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name  = "FLIGHT_ID")
	private Integer flightId;
	
	@Column(name  = "FLIGHT_NUMBER" , unique = true)
	private String flightNumber;
	
	 @ManyToOne
	 @JoinColumn(name = "SOURCE_AIRPORT_ID", nullable = false)
	 private Airport sourceAirport;

	 @ManyToOne
	 @JoinColumn(name = "DESTINATION_AIRPORT_ID", nullable = false)
	 private Airport destinationAirport;
	
	@Column(name  = "DEPARTURE_TIME" ,nullable = false)
	private LocalDateTime departureTime;
	
	@Column(name  = "ARRIVAL_TIME" ,nullable = false)
	private LocalDateTime arrivalTime;
	
	@Column(name  = "TICKET_PRICE" ,nullable = false)
	private BigDecimal ticketPrice;
	
	@Column(name  = "TOTAL_SEATS" ,nullable = false)
	private Integer totalSeats;
	
	@Column(name  = "AVAILABLE_SEATS" ,nullable = false)
	private Integer availableSeats;

	public Integer getFlightId() {
		return flightId;
	}

	public void setFlightId(Integer flightId) {
		this.flightId = flightId;
	}

	public String getFlightNumber() {
		return flightNumber;
	}

	public void setFlightNumber(String flightNumber) {
		this.flightNumber = flightNumber;
	}

	public LocalDateTime getDepartureTime() {
		return departureTime;
	}

	public void setDepartureTime(LocalDateTime departureTime) {
		this.departureTime = departureTime;
	}

	public LocalDateTime getArrivalTime() {
		return arrivalTime;
	}

	public void setArrivalTime(LocalDateTime arrivalTime) {
		this.arrivalTime = arrivalTime;
	}

	public Airport getSourceAirport() {
		return sourceAirport;
	}

	public void setSourceAirport(Airport sourceAirport) {
		this.sourceAirport = sourceAirport;
	}

	public Airport getDestinationAirport() {
		return destinationAirport;
	}

	public void setDestinationAirport(Airport destinationAirport) {
		this.destinationAirport = destinationAirport;
	}

	public BigDecimal getTicketPrice() {
		return ticketPrice;
	}

	public void setTicketPrice(BigDecimal ticketPrice) {
		this.ticketPrice = ticketPrice;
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
}
