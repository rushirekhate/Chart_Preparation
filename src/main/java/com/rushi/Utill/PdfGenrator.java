package com.rushi.Utill;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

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
import com.rushi.repository.CitezanPkanRepo;

import jakarta.servlet.http.HttpServletResponse;

@Component
public class PdfGenrator {


	@Autowired
	private CitezanPkanRepo repo;
	
	public void generate(HttpServletResponse response ,List<CitezanPlan> plans, File f) throws Exception{
		
		
		
		Document document = new Document(PageSize.A4);
		
		 PdfWriter.getInstance(document, response.getOutputStream());
		
		 PdfWriter.getInstance(document, new FileOutputStream(f));
		 
		document.open();
		
		  Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, BaseColor.BLUE);
	        Paragraph title = new Paragraph("Citizen Plan Info", titleFont);
	        title.setAlignment(Element.ALIGN_CENTER);
	        title.setSpacingAfter(15);
	        document.add(title);
	
		
		PdfPTable table = new PdfPTable(6);
		
		 table.setWidthPercentage(100);
	        table.setWidths(new float[]{1.5f, 3f, 3f, 3f, 3f, 3f});
	        table.setSpacingBefore(10f);
		
		table.addCell("Id");
		table.addCell("Citizen Name");
		table.addCell("Plan Name");
		table.addCell("Plam Status");
		table.addCell("Start Date");
		table.addCell("End Date");
		
	
		
		
		
		boolean alternate = false;
		
		for(CitezanPlan plan : plans)
		{
			BaseColor bgColor = alternate ? new BaseColor(230, 230, 230) : BaseColor.WHITE;
			
			table.addCell(String.valueOf(plan.getCitizenId()));
			table.addCell(plan.getCitizenName());
			table.addCell(plan.getPlanName());
			table.addCell(plan.getPlanStatus());
			table.addCell(plan.getPlanStatDate() +"");
			table.addCell(plan.getPlanEndDate()+"");
			
			alternate = !alternate;
		}
		document.add(table);
		document.close();
		
		
	}

}
