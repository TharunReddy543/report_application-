package com.example.report.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.report.DemoApplication;
import com.example.report.dtos.SearchDto;
import com.example.report.model.CitizenPlanInfo;
import com.example.report.service.CitizenPlanInfoService;

@Controller
@RequestMapping("/api/info")
public class CitizenPlanInfoController {

	private CitizenPlanInfoService service;

	public CitizenPlanInfoController(CitizenPlanInfoService service) {
		super();
		this.service = service;

	}

	@PostMapping("/search")
	public String handleSearch(SearchDto req, Model model) {
		System.out.println(req);
		List<CitizenPlanInfo> plans = service.search(req);
		model.addAttribute("plans", plans);
		init(model);
		return "index";
	}

	@GetMapping("/")
	public String indexpage(Model model) {

		init(model);
		return "index";
	}

	private void init(Model model) {
		model.addAttribute("search", new SearchDto());
		model.addAttribute("names", service.getPlansName());
		model.addAttribute("status", service.getPlansStatus());
	}

}
