package com.skybooker.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skybooker.entity.Payment;
import com.skybooker.request.PaymentRequest;
import com.skybooker.service.PaymentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {
	
	private PaymentService paymentService;

	public PaymentController(PaymentService paymentService) {
		this.paymentService = paymentService;
	}
	@PostMapping
	public Payment createpayment(
			@Valid
			@RequestBody PaymentRequest request) {
		return paymentService.createPayment(request);
	}
}
