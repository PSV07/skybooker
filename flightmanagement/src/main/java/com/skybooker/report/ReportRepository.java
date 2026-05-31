package com.skybooker.report;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.skybooker.dto.FlightRevenueDTO;
import com.skybooker.entity.Flight;
import com.skybooker.entity.Payment;

public interface ReportRepository
					extends JpaRepository<Payment, Integer>
{
	@Query("""
		       SELECT COALESCE(SUM(p.amount),0)
		       FROM Payment p
		       WHERE p.paymentStatus='SUCCESS'
		       """)
		Double getTotalRevenue();
	
	@Query("""
			select new com.skybooker.dto.FlightRevenueDTO
			(f.flightNumber,
			SUM(p.amount)
			)	
			from Payment p
			join p.bookingId b
			join b.flight f
			where p.paymentStatus = 'SUCCESS'
			group by f.flightNumber
			""")
		List<FlightRevenueDTO> getRevenueByFlight();
	
	@Query(""" 
			select 
			(f.flightNumber,
			count(b)
			)
			from Booking b
			join b.flight f
			group by f.flightNumber
			""")
	List<Object[]> getBookingCountByFlight();
	
	@Query("""
			SELECT f
			FROM Flight f
			""")
			List<Flight> getOccupancyData();
}
