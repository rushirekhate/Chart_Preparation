package com.rushi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.rushi.Entity.CitezanPlan;

@Repository
public interface CitezanPkanRepo extends JpaRepository<CitezanPlan, Integer> {

	//@Query("select distinct(planName) from CitizenPlan")
	@Query("select distinct(planName) from CitezanPlan")
	public List<String> getPlanNames();
	
	//@Query("select distinct (planStatus) from CitizenPlan")
	 @Query("select distinct(planStatus) from CitezanPlan")
	public List<String> getPlanStatus();
}
