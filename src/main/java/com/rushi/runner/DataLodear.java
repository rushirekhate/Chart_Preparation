package com.rushi.runner;

import java.time.LocalDate;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.rushi.Entity.CitezanPlan;
import com.rushi.repository.CitezanPkanRepo;

@Component
public class DataLodear implements ApplicationRunner {
	
	@Autowired
	private CitezanPkanRepo repo;

	@Override
	public void run(ApplicationArguments args) throws Exception {
		repo.deleteAll(); 
		
		
		CitezanPlan c1 = new CitezanPlan();
		c1.setCitizenName("Ravi");
		c1.setGenger("Male");
		c1.setPlanName("Food Plan");
		c1.setPlanStatus("Approved");
		c1.setPlanStatDate(LocalDate.now());
		c1.setPlanEndDate(LocalDate.now().plusMonths(6));
		c1.setBenefitAmt(500.0);

		CitezanPlan c2 = new CitezanPlan();
		c2.setCitizenName("Sneha");
		c2.setGenger("Female");
		c2.setPlanName("Health Plan");
		c2.setPlanStatus("Approved");
		c2.setPlanStatDate(LocalDate.now());
		c2.setPlanEndDate(LocalDate.now().plusMonths(12));
		c2.setBenefitAmt(1200.0);

		CitezanPlan c3 = new CitezanPlan();
		c3.setCitizenName("Amit");
		c3.setGenger("Male");
		c3.setPlanName("Education Plan");
		c3.setPlanStatus("Denied");
		c3.setPlanStatDate(LocalDate.now());
		c3.setPlanEndDate(LocalDate.now().plusMonths(6));
		c3.setBenefitAmt(0.0);
		c3.setDenialReason("Income too high");

		CitezanPlan c4 = new CitezanPlan();
		c4.setCitizenName("Priya");
		c4.setGenger("Female");
		c4.setPlanName("Child Plan");
		c4.setPlanStatus("Approved");
		c4.setPlanStatDate(LocalDate.now());
		c4.setPlanEndDate(LocalDate.now().plusMonths(18));
		c4.setBenefitAmt(800.0);

		CitezanPlan c5 = new CitezanPlan();
		c5.setCitizenName("Rohit");
		c5.setGenger("Male");
		c5.setPlanName("Pension Plan");
		c5.setPlanStatus("Terminated");
		c5.setPlanStatDate(LocalDate.now().minusYears(1));
		c5.setPlanEndDate(LocalDate.now().plusMonths(6));
		c5.setBenefitAmt(600.0);
		c5.setTerminatedDate(LocalDate.now());
		c5.setTerminationRsn("Fraud");

		CitezanPlan c6 = new CitezanPlan();
		c6.setCitizenName("Anjali");
		c6.setGenger("Female");
		c6.setPlanName("Food Plan");
		c6.setPlanStatus("Approved");
		c6.setPlanStatDate(LocalDate.now());
		c6.setPlanEndDate(LocalDate.now().plusMonths(6));
		c6.setBenefitAmt(450.0);

		CitezanPlan c7 = new CitezanPlan();
		c7.setCitizenName("Vikas");
		c7.setGenger("Male");
		c7.setPlanName("Health Plan");
		c7.setPlanStatus("Denied");
		c7.setPlanStatDate(LocalDate.now());
		c7.setPlanEndDate(LocalDate.now().plusMonths(12));
		c7.setBenefitAmt(0.0);
		c7.setDenialReason("Documents missing");

		CitezanPlan c8 = new CitezanPlan();
		c8.setCitizenName("Komal");
		c8.setGenger("Female");
		c8.setPlanName("Education Plan");
		c8.setPlanStatus("Approved");
		c8.setPlanStatDate(LocalDate.now());
		c8.setPlanEndDate(LocalDate.now().plusMonths(24));
		c8.setBenefitAmt(1500.0);

		CitezanPlan c9 = new CitezanPlan();
		c9.setCitizenName("Nikhil");
		c9.setGenger("Male");
		c9.setPlanName("Child Plan");
		c9.setPlanStatus("Terminated");
		c9.setPlanStatDate(LocalDate.now().minusMonths(9));
		c9.setPlanEndDate(LocalDate.now());
		c9.setBenefitAmt(700.0);
		c9.setTerminatedDate(LocalDate.now());
		c9.setTerminationRsn("Policy breach");

		CitezanPlan c10 = new CitezanPlan();
		c10.setCitizenName("Neha");
		c10.setGenger("Female");
		c10.setPlanName("Pension Plan");
		c10.setPlanStatus("Approved");
		c10.setPlanStatDate(LocalDate.now());
		c10.setPlanEndDate(LocalDate.now().plusMonths(18));
		c10.setBenefitAmt(1000.0);

		CitezanPlan c11 = new CitezanPlan();
		c11.setCitizenName("Sumit");
		c11.setGenger("Male");
		c11.setPlanName("Food Plan");
		c11.setPlanStatus("Denied");
		c11.setPlanStatDate(LocalDate.now());
		c11.setPlanEndDate(LocalDate.now().plusMonths(3));
		c11.setBenefitAmt(0.0);
		c11.setDenialReason("Fake ID");

		CitezanPlan c12 = new CitezanPlan();
		c12.setCitizenName("Pooja");
		c12.setGenger("Female");
		c12.setPlanName("Health Plan");
		c12.setPlanStatus("Approved");
		c12.setPlanStatDate(LocalDate.now());
		c12.setPlanEndDate(LocalDate.now().plusMonths(9));
		c12.setBenefitAmt(980.0);

		CitezanPlan c13 = new CitezanPlan();
		c13.setCitizenName("Arjun");
		c13.setGenger("Male");
		c13.setPlanName("Education Plan");
		c13.setPlanStatus("Approved");
		c13.setPlanStatDate(LocalDate.now());
		c13.setPlanEndDate(LocalDate.now().plusMonths(36));
		c13.setBenefitAmt(2500.0);

		CitezanPlan c14 = new CitezanPlan();
		c14.setCitizenName("Riya");
		c14.setGenger("Female");
		c14.setPlanName("Child Plan");
		c14.setPlanStatus("Terminated");
		c14.setPlanStatDate(LocalDate.now().minusYears(2));
		c14.setPlanEndDate(LocalDate.now());
		c14.setBenefitAmt(550.0);
		c14.setTerminatedDate(LocalDate.now());
		c14.setTerminationRsn("Eligibility expired");

		CitezanPlan c15 = new CitezanPlan();
		c15.setCitizenName("Karan");
		c15.setGenger("Male");
		c15.setPlanName("Pension Plan");
		c15.setPlanStatus("Approved");
		c15.setPlanStatDate(LocalDate.now());
		c15.setPlanEndDate(LocalDate.now().plusMonths(24));
		c15.setBenefitAmt(2000.0);

		CitezanPlan c16 = new CitezanPlan();
		c16.setCitizenName("Naina");
		c16.setGenger("Female");
		c16.setPlanName("Food Plan");
		c16.setPlanStatus("Denied");
		c16.setPlanStatDate(LocalDate.now());
		c16.setPlanEndDate(LocalDate.now().plusMonths(1));
		c16.setBenefitAmt(0.0);
		c16.setDenialReason("Underage");

		CitezanPlan c17 = new CitezanPlan();
		c17.setCitizenName("Dev");
		c17.setGenger("Male");
		c17.setPlanName("Health Plan");
		c17.setPlanStatus("Approved");
		c17.setPlanStatDate(LocalDate.now());
		c17.setPlanEndDate(LocalDate.now().plusMonths(6));
		c17.setBenefitAmt(670.0);

		CitezanPlan c18 = new CitezanPlan();
		c18.setCitizenName("Meena");
		c18.setGenger("Female");
		c18.setPlanName("Education Plan");
		c18.setPlanStatus("Approved");
		c18.setPlanStatDate(LocalDate.now());
		c18.setPlanEndDate(LocalDate.now().plusMonths(18));
		c18.setBenefitAmt(1340.0);

		CitezanPlan c19 = new CitezanPlan();
		c19.setCitizenName("Soham");
		c19.setGenger("Male");
		c19.setPlanName("Child Plan");
		c19.setPlanStatus("Terminated");
		c19.setPlanStatDate(LocalDate.now().minusMonths(14));
		c19.setPlanEndDate(LocalDate.now());
		c19.setBenefitAmt(410.0);
		c19.setTerminatedDate(LocalDate.now());
		c19.setTerminationRsn("Fraud");

		CitezanPlan c20 = new CitezanPlan();
		c20.setCitizenName("Divya");
		c20.setGenger("Female");
		c20.setPlanName("Pension Plan");
		c20.setPlanStatus("Approved");
		c20.setPlanStatDate(LocalDate.now());
		c20.setPlanEndDate(LocalDate.now().plusMonths(30));
		c20.setBenefitAmt(2800.0);

		CitezanPlan c21 = new CitezanPlan();
		c21.setCitizenName("Harsh");
		c21.setGenger("Male");
		c21.setPlanName("Food Plan");
		c21.setPlanStatus("Denied");
		c21.setPlanStatDate(LocalDate.now());
		c21.setPlanEndDate(LocalDate.now().plusMonths(3));
		c21.setBenefitAmt(0.0);
		c21.setDenialReason("Duplicate Entry");

		CitezanPlan c22 = new CitezanPlan();
		c22.setCitizenName("Isha");
		c22.setGenger("Female");
		c22.setPlanName("Health Plan");
		c22.setPlanStatus("Approved");
		c22.setPlanStatDate(LocalDate.now());
		c22.setPlanEndDate(LocalDate.now().plusMonths(12));
		c22.setBenefitAmt(1450.0);

		CitezanPlan c23 = new CitezanPlan();
		c23.setCitizenName("Manav");
		c23.setGenger("Male");
		c23.setPlanName("Education Plan");
		c23.setPlanStatus("Approved");
		c23.setPlanStatDate(LocalDate.now());
		c23.setPlanEndDate(LocalDate.now().plusMonths(18));
		c23.setBenefitAmt(1650.0);

		CitezanPlan c24 = new CitezanPlan();
		c24.setCitizenName("Sana");
		c24.setGenger("Female");
		c24.setPlanName("Child Plan");
		c24.setPlanStatus("Approved");
		c24.setPlanStatDate(LocalDate.now());
		c24.setPlanEndDate(LocalDate.now().plusMonths(12));
		c24.setBenefitAmt(620.0);

		CitezanPlan c25 = new CitezanPlan();
		c25.setCitizenName("Yash");
		c25.setGenger("Male");
		c25.setPlanName("Pension Plan");
		c25.setPlanStatus("Approved");
		c25.setPlanStatDate(LocalDate.now());
		c25.setPlanEndDate(LocalDate.now().plusMonths(36));
		c25.setBenefitAmt(3000.0);

		CitezanPlan c26 = new CitezanPlan();
		c26.setCitizenName("Aarti");
		c26.setGenger("Female");
		c26.setPlanName("Food Plan");
		c26.setPlanStatus("Terminated");
		c26.setPlanStatDate(LocalDate.now().minusMonths(5));
		c26.setPlanEndDate(LocalDate.now());
		c26.setBenefitAmt(470.0);
		c26.setTerminatedDate(LocalDate.now());
		c26.setTerminationRsn("Non-Cooperation");

		CitezanPlan c27 = new CitezanPlan();
		c27.setCitizenName("Tushar");
		c27.setGenger("Male");
		c27.setPlanName("Health Plan");
		c27.setPlanStatus("Approved");
		c27.setPlanStatDate(LocalDate.now());
		c27.setPlanEndDate(LocalDate.now().plusMonths(15));
		c27.setBenefitAmt(890.0);

		CitezanPlan c28 = new CitezanPlan();
		c28.setCitizenName("Snehal");
		c28.setGenger("Female");
		c28.setPlanName("Education Plan");
		c28.setPlanStatus("Approved");
		c28.setPlanStatDate(LocalDate.now());
		c28.setPlanEndDate(LocalDate.now().plusMonths(20));
		c28.setBenefitAmt(1750.0);

		CitezanPlan c29 = new CitezanPlan();
		c29.setCitizenName("Omkar");
		c29.setGenger("Male");
		c29.setPlanName("Child Plan");
		c29.setPlanStatus("Denied");
		c29.setPlanStatDate(LocalDate.now());
		c29.setPlanEndDate(LocalDate.now().plusMonths(8));
		c29.setBenefitAmt(0.0);
		c29.setDenialReason("Lack of documents");

		CitezanPlan c30 = new CitezanPlan();
		c30.setCitizenName("Rachana");
		c30.setGenger("Female");
		c30.setPlanName("Pension Plan");
		c30.setPlanStatus("Approved");
		c30.setPlanStatDate(LocalDate.now());
		c30.setPlanEndDate(LocalDate.now().plusMonths(24));
		c30.setBenefitAmt(2200.0);

		// Save all to DB
		repo.saveAll(Arrays.asList(
		    c1, c2, c3, c4, c5, c6, c7, c8, c9, c10,
		    c11, c12, c13, c14, c15, c16, c17, c18, c19, c20,
		    c21, c22, c23, c24, c25, c26, c27, c28, c29, c30
		));

		
		
		
		
	}

}
