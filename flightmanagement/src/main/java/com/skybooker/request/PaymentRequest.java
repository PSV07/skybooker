package com.skybooker.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PaymentRequest {

	@NotNull(message = "Booking Id is required")
	private Integer bookingId;
	
	@NotBlank(message = "Payment Method is required")
	private String paymentMethod;

	public Integer getBookingId() {
		return bookingId;
	}

	public void setBookingId(Integer bookingId) {
		this.bookingId = bookingId;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymrntMethod) {
		this.paymentMethod = paymrntMethod;
	}
}
