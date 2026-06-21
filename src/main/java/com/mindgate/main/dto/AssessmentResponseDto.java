package com.mindgate.main.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AssessmentResponseDto {

	private String assessmentId;
	private String jobName;
	private String interviewerName;
	private String candidateName;
	private int rating;
	private String strength;
	private String weakness;
	private String result;
	
}
