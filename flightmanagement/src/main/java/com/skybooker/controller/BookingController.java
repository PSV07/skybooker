package com.skybooker.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skybooker.entity.Booking;
import com.skybooker.request.BookingRequest;
import com.skybooker.service.BookingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/booking")
public class BookingController {

	private final BookingService bookingservice;

	public BookingController(BookingService bookingservice) {
		this.bookingservice = bookingservice;
	}
	
	@PostMapping
	public Booking createBooking(
			@Valid
			@RequestBody BookingRequest request) {
		return bookingservice.createBooking(request);
	}
}
