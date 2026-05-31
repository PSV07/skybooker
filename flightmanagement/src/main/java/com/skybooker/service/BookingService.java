package com.skybooker.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.skybooker.entity.Booking;
import com.skybooker.entity.Flight;
import com.skybooker.entity.Passenger;
import com.skybooker.entity.User;
import com.skybooker.exception.BusinessException;
import com.skybooker.exception.ResourceNotFoundException;
import com.skybooker.repository.*;
import com.skybooker.request.BookingRequest;

import jakarta.transaction.Transactional;

@Service
public class BookingService {

	private final BookingRepository bookingRepository;
	private final FlightRepository flightRepository;
    private final UserRepository userRepository;
    private final PassengerRepository passengerRepository;

    public BookingService(
            BookingRepository bookingRepository,
            FlightRepository flightRepository,
            UserRepository userRepository,
            PassengerRepository passengerRepository) {

        this.bookingRepository = bookingRepository;
        this.flightRepository = flightRepository;
        this.userRepository = userRepository;
        this.passengerRepository = passengerRepository;
    }

    @Transactional
    public Booking createBooking(BookingRequest request) {
    	
    	// Fetch User
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));
    	
        Flight flight =
                flightRepository.findById(request.getFlightId())
                        .orElseThrow(() ->
                                new BusinessException("Flight not found"));

        // CRITICAL BUSINESS LOGIC
//        if(true){
//            throw new RuntimeException("Testing Transaction Rollback");
//        }
        
        if (flight.getAvailableSeats() <= 0) {
            throw new BusinessException("No seats available");
        }

        
        // Create Booking
        Booking booking = new Booking();

        booking.setUser(user);
        booking.setFlight(flight);
        booking.setBookingDate(LocalDateTime.now());
        booking.setBookingStatus("PENDING");
        booking.setTotalAmount(flight.getTicketPrice());

        
        // Save Booking              
        booking = bookingRepository.save(booking);

        // Create Passenger
        Passenger passenger = new Passenger();

        passenger.setBookingId(booking);
        passenger.setPassengerName(request.getPassengerName());
        passenger.setAge(request.getAge());
        passenger.setGender(request.getGender());

        passengerRepository.save(passenger);
        // Reduce seats
        

        flightRepository.save(flight);

        return booking;
	
    }

}
