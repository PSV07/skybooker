package com.skybooker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skybooker.entity.Payment;

public interface PaymentRepository 
							extends JpaRepository<Payment, Integer>	
{

}
