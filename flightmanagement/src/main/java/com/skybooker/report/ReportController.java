package com.skybooker.report;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skybooker.dto.FlightRevenueDTO;
import com.skybooker.dto.OccupancyReportDTO;
import com.skybooker.dto.RevenueReportDTO;

@RestController
@RequestMapping("/api/report")
public class ReportController {

	private final ReportService reportService;
	
	
	public ReportController(ReportService reportService) {
		
		this.reportService = reportService;
	}


	@GetMapping("/revenue")
	public RevenueReportDTO revenue() {
		return reportService.getRevenue();
	}
	
	@GetMapping("/flight-revenue")
	public List<FlightRevenueDTO> flightRevenue() {
		return reportService.getRevenueByFlight();
	}
	
	@GetMapping("/occupancy")
	public List<OccupancyReportDTO> occupancy() {
		return reportService.getOccupancyReport();
	}
}
