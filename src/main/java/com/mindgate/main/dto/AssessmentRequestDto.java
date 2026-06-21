package com.mindgate.main.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AssessmentRequestDto {

	private String assessmentId;
	private String interviewId;
	private int rating;
	private String strength;
	private String weakness;
	private String result;
	
}
