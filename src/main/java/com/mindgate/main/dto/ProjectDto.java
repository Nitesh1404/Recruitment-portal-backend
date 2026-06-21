package com.mindgate.main.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProjectDto {
       
	private String projectId;
    private String projectName;
    private double projectBudget;
    private double remainingBudget;
    private String projectManagerid;

    //Constructor
    public ProjectDto() {
  	   
	}
}
