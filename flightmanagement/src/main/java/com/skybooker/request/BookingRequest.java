package com.skybooker.request;

import jakarta.validation.constraints.*;

public class BookingRequest {

	@NotNull(message = "User Id is required")
    private Integer userId;

	@NotNull(message = "Flight Id is required")
    private Integer flightId;

    public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public Integer getFlightId() {
		return flightId;
	}

	public void setFlightId(Integer flightId) {
		this.flightId = flightId;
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

	@NotBlank(message = "Name is required")
	private String passengerName;

	@Min(value = 1, message = "Age must be grater than 0")
    private Integer age;

	@NotBlank(message = "Gender is required")
    private String gender;

    // Getters and Setters
}
