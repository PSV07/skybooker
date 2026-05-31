package com.skybooker.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;


import jakarta.persistence.*;

@Entity
@Table(name = "PAYMENTS")
public class Payment {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "PAYMENT_ID")
	private Integer paymentId;
	
	@OneToOne
	@JoinColumn(name = "BOOKING_ID", nullable = false)
	private Booking bookingId;
	
	@Column(name = "PAYMENT_METHOD" , nullable = false)
	private String paymentMethod;
	
	@Column(name = "PAYMENT_STATUS" , nullable = false)
	private String paymentStatus;
	
	@Column(name = "AMOUNT" , nullable = false)
	private BigDecimal amount;
	
	@Column(name = "PAYMENT_DATE" , nullable  = false)
	private LocalDateTime paymentDate;

	public Integer getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(Integer paymentId) {
		this.paymentId = paymentId;
	}

	public Booking getBookingId() {
		return bookingId;
	}

	public void setBookingId(Booking bookingId) {
		this.bookingId = bookingId;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public LocalDateTime getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(LocalDateTime paymentDate) {
		this.paymentDate = paymentDate;
	}
}
