package com.rushi.request;

import java.time.LocalDate;

import lombok.Data;

@Data
public class SerchRequest {
	
	private String genger;
	private String planName;
	private String planStatus;
	private String planStatDate;
	private String planEndDate;

}
