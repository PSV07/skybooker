package com.skybooker.dto;

public class RevenueReportDTO {

	private Double totalRevenue;

	public Double getTotalRevenue() {
		return totalRevenue;
	}

	public void setTotalRevenue(Double totalRevenue) {
		this.totalRevenue = totalRevenue;
	}

	public RevenueReportDTO(Double totalRevenue) {
		
		this.totalRevenue = totalRevenue;
	}
}
