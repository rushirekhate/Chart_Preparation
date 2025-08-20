package com.rushi.service;

import java.util.List;

import com.rushi.Entity.CitezanPlan;
import com.rushi.request.SerchRequest;

import jakarta.servlet.http.HttpServletResponse;

public interface CitizanService {
	
	public List<String> getPlanNames();
	
	public List<String> getPlanStatus();
	
	public List<CitezanPlan> serch(SerchRequest request);
	
	public boolean exportExcel(HttpServletResponse response) throws Exception;
	
	public boolean exportPdf(HttpServletResponse response) throws Exception;

}
