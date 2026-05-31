package com.skybooker.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "PASSENGERS")
public class Passenger {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "PASSENGER_ID")
	private Integer passenger_id; 
	
	@ManyToOne
	@JoinColumn(name = "BOOKING_ID", nullable= false )
	private Booking bookingId;
	
	@Column(name = "PASSENGER_NAME")
	private String passengerName;
	
	@Column(name = "AGE")
	private Integer age;
	
	@Column(name = "GENDER")
	private String gender;
	
	@Column(name = "SEAT_NUMBER")
	private Integer seatNo;

	public Integer getPassenger_id() {
		return passenger_id;
	}

	public void setPassenger_id(Integer passenger_id) {
		this.passenger_id = passenger_id;
	}

	public Booking getBookingId() {
		return bookingId;
	}

	public void setBookingId(Booking bookingId) {
		this.bookingId = bookingId;
	}

	public String getPassengerName() {
		return passengerName;
	}

	public void setPassengerName(String passengerName) {
		this.passengerName = passengerName;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Integer getSeatNo() {
		return seatNo;
	}

	public void setSeatNo(Integer seatNo) {
		this.seatNo = seatNo;
	}
	
}
