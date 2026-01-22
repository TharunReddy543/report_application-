package com.example.report.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.report.dtos.SearchDto;
import com.example.report.model.CitizenPlanInfo;
import com.example.report.repo.CitizenPlanInfoRepo;
@Service
public class CitizenPlanInfoServiceImpl implements CitizenPlanInfoService {

	private CitizenPlanInfoRepo repo;
	
	public CitizenPlanInfoServiceImpl(CitizenPlanInfoRepo repo) {
		super();
		this.repo = repo;
	}

	@Override
	public List<String> getPlansName() {
		
		return repo.getPlanNames();
	}

	@Override
	public List<String> getPlansStatus() {
		
		return repo.getPlanStatus();
	}

	@Override
	public List<CitizenPlanInfo> search(SearchDto dto) {
		
		return repo.findAll();
	}

	@Override
	public Boolean exportExcel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Boolean exportPdf() {
		// TODO Auto-generated method stub
		return null;
	}

}
