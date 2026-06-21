package com.mindgate.main.domain;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Assessment {
          
	private String assessmentId;
	private String interviewId;
	private int rating;
	private String strength;
	private String weakness;
	private String result;
	
}
