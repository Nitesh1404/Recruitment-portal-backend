package com.mindgate.main.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SelectedCandidateReportDTO {
	private String candidateId;
	private String candidateName;
	private String email;
	private Long phoneNumber;
	private String jobTitle;
	private int experience;
}
