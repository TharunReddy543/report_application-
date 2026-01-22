package com.example.report.service;

import java.util.List;

import com.example.report.dtos.SearchDto;
import com.example.report.model.CitizenPlanInfo;
public interface CitizenPlanInfoService {

	public List<String> getPlansName();

	public List<String> getPlansStatus();

	public List<CitizenPlanInfo> search(SearchDto dto);

	public Boolean exportExcel();

	public Boolean exportPdf();

}
