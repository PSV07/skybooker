package com.skybooker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skybooker.entity.Cancellation;

public interface CancellationRepository 
							extends JpaRepository<Cancellation, Integer>
{

}
