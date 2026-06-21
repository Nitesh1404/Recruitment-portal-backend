package com.mindgate.main.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mindgate.main.domain.Employee;
import com.mindgate.main.repository.EmployeeRepository;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JobForPmDto {
	
	private String jobId;
    private String jobTitle;
    private String projectName;
    private String teamLeadName;
    private String skill1;
    private String skill2;
    private String skill3;
    private String skill4;
    private int experience;
    private String isPosted;
    private String jdStatus;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern="dd-MM-yyyy")
    private LocalDate createdDate;
    private int openings;
    private String description;
	
}
