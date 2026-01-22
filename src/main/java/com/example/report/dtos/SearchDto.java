package com.example.report.dtos;

import java.time.LocalDate;

import lombok.Data;

@Data
public class SearchDto {
	private String planName;
	private String planStatuses;
	private String gender;
	private LocalDate startDate;
	private LocalDate endDate;
}
