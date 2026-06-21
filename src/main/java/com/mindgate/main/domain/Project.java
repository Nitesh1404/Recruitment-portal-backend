package com.mindgate.main.domain;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Project {
       
	private String projectId;
    private String projectName;
    private String skillsRequired;
    private double projectBudget;
    private double remainingBudget;
    private String projectManagerid;

    //Constructor
    public Project() {
    
   	}
}
