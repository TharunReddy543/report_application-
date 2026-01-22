package com.example.report.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.report.model.CitizenPlanInfo;

public interface CitizenPlanInfoRepo extends JpaRepository<CitizenPlanInfo, Integer> {

	@Query("select distinct(planName) from CitizenPlanInfo")
	public List<String> getPlanNames();

	@Query("select distinct(status) from CitizenPlanInfo")
	public List<String> getPlanStatus();
}
