package com.example.report.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class CitizenPlanInfo {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String name;
	private String gender;
	private String planName;
	private String status;
	private LocalDate startDate;
	private LocalDate endDate;
	private Double benefitAmount;
	private String denialReason;
	private String terinationReason;
	private LocalDate terminationDate;

}
