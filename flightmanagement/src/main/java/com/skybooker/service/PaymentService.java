package com.skybooker.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.skybooker.repository.*;
import com.skybooker.request.PaymentRequest;
import com.skybooker.entity.*;
import com.skybooker.exception.BusinessException;
import com.skybooker.exception.ResourceNotFoundException;

import jakarta.transaction.Transactional;

@Service
public class PaymentService {

	private final BookingRepository bookingRepository;
	private final PaymentRepository paymentRepository;
	private final FlightRepository flightRepository;
	
	


	public PaymentService(BookingRepository bookingRepository, 
						PaymentRepository paymentRepository,
						FlightRepository flightRepository) {
		
		this.bookingRepository = bookingRepository;
		this.paymentRepository = paymentRepository;
		this.flightRepository = flightRepository;
	}


	@Transactional
	public Payment createPayment(
	        PaymentRequest request)
	{
	Booking booking =
	        bookingRepository.findById(
	                request.getBookingId())
	        .orElseThrow(() ->
	                new ResourceNotFoundException(
	                        "Booking not found"));
	
	Payment payment = new Payment();
	
	payment.setBookingId(booking);

	payment.setPaymentMethod(
	        request.getPaymentMethod());

	payment.setPaymentStatus("SUCCESS");

	payment.setAmount(
	        booking.getTotalAmount());

	payment.setPaymentDate(
	        LocalDateTime.now());
	booking.setBookingStatus("CONFIRMED");
	
	Flight flight= booking.getFlight();
	
	if (flight.getAvailableSeats() <= 0) {
	    throw new BusinessException("No seats available");
	}
	flight.setAvailableSeats(flight.getAvailableSeats()- 1);
	
	flightRepository.save(flight);
	bookingRepository.save(booking);
	return paymentRepository.save(payment);

	}
}