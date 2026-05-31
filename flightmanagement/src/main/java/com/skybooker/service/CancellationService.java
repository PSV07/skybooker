package com.skybooker.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.skybooker.entity.Booking;
import com.skybooker.entity.Cancellation;
import com.skybooker.entity.Flight;
import com.skybooker.exception.BusinessException;
import com.skybooker.exception.ResourceNotFoundException;
import com.skybooker.repository.*;
import com.skybooker.request.CancellationRequest;

import jakarta.transaction.Transactional;

@Service
public class CancellationService {

	private final CancellationRepository cancellationRepository;
	private final BookingRepository bookingRepository;
	private final FlightRepository flightRepository;
	
	public CancellationService(CancellationRepository cancellationRepository, 
								BookingRepository bookingRepository,
								FlightRepository flightRepository) {
							
		this.cancellationRepository = cancellationRepository;
		this.bookingRepository = bookingRepository;
		this.flightRepository = flightRepository;
	}
	
	@Transactional
	public Cancellation cancelBooking(
			CancellationRequest request) {
		
		Booking booking = 
				bookingRepository.findById(request.getBookingid())
				.orElseThrow(()->
					new ResourceNotFoundException("Booking not found")
				);
		
		if ("CANCELLED".equals(
		        booking.getBookingStatus())) {

		    throw new BusinessException(
		            "Booking already cancelled");
		}
		
		Flight flight =  booking.getFlight();
		flight.setAvailableSeats(flight.getAvailableSeats()+1);
		
		booking.setBookingStatus("Cancelled");
		
		Cancellation cancel = new Cancellation();
		
		cancel.setBookingId(booking);
		cancel.setReason(request.getReason());
		cancel.setRefundAmount(booking.getTotalAmount());
		cancel.setCancellationDate(LocalDateTime.now());
		
		flightRepository.save(flight);
		bookingRepository.save(booking);
		
		return cancellationRepository.save(cancel);
	}
	
	
}
