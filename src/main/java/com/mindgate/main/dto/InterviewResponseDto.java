package com.mindgate.main.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class InterviewResponseDto {
	private String interviewId;
    private String candidateName;
    private String jobName;
    private String interviewerName;
    private String interviewStatus;
    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern="dd-MM-yyyy")
    private LocalDate interviewDate;
    
    private String meetLink;
}
