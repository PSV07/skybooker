package com.skybooker.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "CANCELLATIONS")
public class Cancellation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "CANCELLATION_ID")
	private Integer cancellationId;
	
	@OneToOne
	@JoinColumn(name = "BOOKING_ID")
	private Booking bookingId;
	
	@Column(name = "CANCELLATION_DATE", nullable = false)
	private LocalDateTime cancellationDate;
	
	@Column(name = "REFUND_AMOUNT", nullable = false)
	private BigDecimal refundAmount;
	
	@Column(name = "Reason", nullable = false)
	private String reason;

	public Integer getCancellationId() {
		return cancellationId;
	}

	public void setCancellationId(Integer cancellationId) {
		this.cancellationId = cancellationId;
	}

	public Booking getBookingId() {
		return bookingId;
	}

	public void setBookingId(Booking bookingId) {
		this.bookingId = bookingId;
	}

	public LocalDateTime getCancellationDate() {
		return cancellationDate;
	}

	public void setCancellationDate(LocalDateTime cancellationDate) {
		this.cancellationDate = cancellationDate;
	}

	public BigDecimal getRefundAmount() {
		return refundAmount;
	}

	public void setRefundAmount(BigDecimal refundAmount) {
		this.refundAmount = refundAmount;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}
	
}
