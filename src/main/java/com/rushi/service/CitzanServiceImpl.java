package com.rushi.service;

import java.io.FileOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Formatter;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import java.io.File;
import java.io.FileOutputStream;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.rushi.Entity.CitezanPlan;
import com.rushi.Utill.EmailUtil;
import com.rushi.Utill.ExcelGrnrator;
import com.rushi.Utill.PdfGenrator;
import com.rushi.repository.CitezanPkanRepo;
import com.rushi.request.SerchRequest;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;

@Service  
public class CitzanServiceImpl implements CitizanService{


	@Autowired
	private CitezanPkanRepo repo;
	
	@Autowired
	private ExcelGrnrator excelGenrator;
	
	@Autowired
	private PdfGenrator pdfGenrator;
	
	@Autowired
	private EmailUtil emailUtil;
	
	@Override
	public List<String> getPlanNames() {
		return repo.getPlanNames();
	}

	@Override
	public List<String> getPlanStatus() {
		return repo.getPlanStatus();
	}

	@Override
	public List<CitezanPlan> serch(SerchRequest request) {
		
		CitezanPlan entity = new CitezanPlan();
		
		if(null != request.getPlanName() && !"".equals(request.getPlanName())) {
			
			entity.setPlanName(request.getPlanName());
			
		}
		
		if(null != request.getPlanStatus() && !"".equals(request.getPlanStatus()))
		{
			entity.setPlanStatus(request.getPlanStatus());
		}
		if(null != request.getGenger() && !"".equals(request.getGenger())){
			entity.setGenger(request.getGenger());
		}
		
	/*	if(null != request.getPlanStatDate() && !"".equals(request.getPlanStatDate()))
		{
			String startDate = request.getPlanStatDate();
			
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
			
			LocalDate localDate = LocalDate.parse(startDate, formatter);
			
			entity.setPlanStatDate(localDate);
		}*/
		
		if (null != request.getPlanStatDate() && !"".equals(request.getPlanStatDate())) {
		    String startDate = request.getPlanStatDate();
		    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		    LocalDate localDate = LocalDate.parse(startDate, formatter);
		    entity.setPlanStatDate(localDate);
		}
		
		if (null != request.getPlanEndDate() && !"".equals(request.getPlanEndDate())) {
		    String endDate = request.getPlanEndDate();
		    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		    LocalDate localDate = LocalDate.parse(endDate, formatter);
		    entity.setPlanEndDate(localDate);
		}
		
		return repo.findAll(Example.of(entity));
	}

	@Override
	public boolean exportExcel(HttpServletResponse response) throws Exception {
		
		File f = new File("plan.xls");
		List<CitezanPlan> plans =repo.findAll();
		
		excelGenrator.generate(response, plans, f);
		
		String subject = "Test mail body";
		String body ="<h1>Test mail body</h1>";
		String to="rushirekhate@gmail.com";
		
		
		
		emailUtil.sendEmail(subject, body, to, f);
		f.delete();
		return true;
	}

	@Override
	public boolean exportPdf(HttpServletResponse response) throws Exception {
		
		File f = new File("plans.pdf");
		
		List<CitezanPlan> plans = repo.findAll();
		pdfGenrator.generate(response, plans, f);
		

		String subject = "Test mail body";
		String body ="<h1>Test mail body</h1>";
		String to="rushirekhate@gmail.com";
		emailUtil.sendEmail(subject, body, to, f);
		
		f.delete();
		
		return true;
	}

	
	 

}
