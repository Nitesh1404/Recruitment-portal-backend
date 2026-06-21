package com.mindgate.main.domain;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Job {
	
	private String jobId;
	@NotBlank(message="Project Id cannot be empty")
	private String projectId;
	@NotBlank(message="teamLead Id cannot be empty")
	private String teamLeadId;
	@NotBlank(message="Job Title cannot be empty")
	private String jobTitle;
	@NotBlank(message="skill-1 cannot be empty")
	private String skill1;
	@NotBlank(message="skill-2 cannot be empty")
	private String skill2;
	private String skill3;
	private String skill4;
	private int experience;
	private String isPosted;
	private String jdStatus;
	private LocalDate createdDate;
	@NotBlank(message="Openings cannot be empty")
	private int openings;
	
//	@NotBlank(message="Job decsription must not be blank")
	private String jobDescription;
	
	//Constructor
	public Job() {

	}

	
	
}
