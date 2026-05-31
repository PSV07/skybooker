package com.skybooker.report;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.skybooker.dto.FlightRevenueDTO;
import com.skybooker.dto.OccupancyReportDTO;
import com.skybooker.dto.RevenueReportDTO;
import com.skybooker.entity.Flight;

@Service
public class ReportService {

	private final ReportRepository reportRepository;

	public ReportService(ReportRepository reportRepository) {
		this.reportRepository = reportRepository;
	}
	
	public RevenueReportDTO getRevenue() {
		Double revenue = reportRepository.getTotalRevenue();
		
		return new RevenueReportDTO(revenue);
		
	}
	
	public List<FlightRevenueDTO> getRevenueByFlight(){
		return reportRepository.getRevenueByFlight();
	}
	
	public List<OccupancyReportDTO>
	getOccupancyReport() {

	    List<Flight> flights =
	            reportRepository
	                    .getOccupancyData();

	    List<OccupancyReportDTO> result =
	            new ArrayList<>();

	    for (Flight flight : flights) {

	        double occupancy =
	                ((double)
	                 (flight.getTotalSeats()
	                  - flight.getAvailableSeats())
	                 / flight.getTotalSeats())
	                * 100;

	        result.add(
	                new OccupancyReportDTO(
	                        flight.getFlightNumber(),
	                        flight.getTotalSeats(),
	                        flight.getAvailableSeats(),
	                        occupancy
	                )
	        );
	    }

	    return result;
	}
	
}
