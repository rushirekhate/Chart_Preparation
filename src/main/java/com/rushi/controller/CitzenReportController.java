package com.rushi.controller;


import java.util.List;

import org.apache.catalina.filters.ExpiresFilter.XHttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.rushi.Entity.CitezanPlan;
import com.rushi.repository.CitezanPkanRepo;
import com.rushi.request.SerchRequest;
import com.rushi.service.CitzanServiceImpl;

import jakarta.servlet.http.HttpServletResponse;


@Controller
public class CitzenReportController {
	

	@Autowired
	private CitzanServiceImpl service;
	
	/*@GetMapping("/excel")
	public void excelExport(XHttpServletResponse response) throws Exception{
		
		response.setContentType("application/octet-stream");
		
		response.addHeader("Content-Disposition", "attachment;filename=plans.xls");
		
		service.exportExcel(response);
	}*/
	@GetMapping("/pdf")
	public void pdfExport(HttpServletResponse response, Model model) throws Exception {
	    response.setContentType("application/pdf");
	    response.setHeader("Content-Disposition", "attachment;filename=plans.pdf");
	    
	    service.exportPdf(response);
	}
	
	
	@GetMapping("/excel")
	public void excelExport(HttpServletResponse response) throws Exception {
	    response.setContentType("application/octet-stream");
	    response.setHeader("Content-Disposition", "attachment;filename=plans.xls");
	    
	    service.exportExcel(response);
	}
	
	
	@PostMapping("/search")
	public String handelSearch(@ModelAttribute("search")  SerchRequest serch,Model model)
	{
		//System.err.println("____________________________________________\n\n\n\n\n\n\n\n\n\n\n\n\n");
		//System.out.println(serch);
		//System.err.println("____________________________________________");

		                 List<CitezanPlan> plans =  service.serch(serch);
		                 
		                 model.addAttribute("plans", plans);
		                 
		                 extracted(model);
		return "index";
	}
	
	
	@GetMapping("/")
	public String indexPage(Model model)
	{
		
		model.addAttribute("search",new SerchRequest());
		extracted(model);
		
		return"index";
	}


	private void extracted(Model model) {
		//model.addAttribute("search",new SerchRequest());
		model.addAttribute("names", service.getPlanNames());
		model.addAttribute("status", service.getPlanStatus());
	}
	
	
	
	

}
