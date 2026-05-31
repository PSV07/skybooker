package com.skybooker.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skybooker.entity.Cancellation;
import com.skybooker.request.CancellationRequest;
import com.skybooker.service.CancellationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cancel")
public class CancellationController {

	private CancellationService cancellationService;

	public CancellationController(CancellationService cancellationService) {
		this.cancellationService = cancellationService;
	}
	
	@PostMapping
	public Cancellation createCancellation(
			@Valid
			@RequestBody CancellationRequest request) {
		return cancellationService.cancelBooking(request);
	}
	
}
