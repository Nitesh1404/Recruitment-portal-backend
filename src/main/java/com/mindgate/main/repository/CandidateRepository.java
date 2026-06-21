package com.mindgate.main.repository;

import java.util.List;

import com.mindgate.main.domain.Candidate;
import com.mindgate.main.domain.Job;
import com.mindgate.main.dto.CandidateDto;
import com.mindgate.main.dto.SelectedCandidateReportDTO;

public interface CandidateRepository {

	public CandidateDto getCandidateById(String candidateId);
    public List<CandidateDto> filterCandidate(Job jobDomain);
    public boolean addCandidate(Candidate candidateDomain);
    public boolean updateIsSelectionMailSent(String candidateId);
    public boolean updateIsInvitationMailSent(String candidateId);
    public boolean updateIsShortlisted(Candidate candidateDomain);
    public List<CandidateDto> getAllSelectedCandidate();
    public List<CandidateDto> getAllCandidate();
    public List<SelectedCandidateReportDTO> getAllCandidateForReport();
	boolean updateCandidate(String candidateId);
}
