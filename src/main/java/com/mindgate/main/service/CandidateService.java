package com.mindgate.main.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mindgate.main.domain.Candidate;
import com.mindgate.main.dto.CandidateDto;

public interface CandidateService {
	public List<CandidateDto> filterCandidate(String jobId);
    public boolean addCandidate(Candidate candidateDomain);
    public boolean sendSelectionMail(String candidateId);
    public boolean sendInvitationMail(String candidateId);
    public List<CandidateDto> getAllSelectedCandidate();
    public List<CandidateDto> getAllCandidate();
    public CandidateDto getCandidateById(String candidateId);
    public boolean shortlistCandidate(String candidateId);
	boolean updateCandidate(String candidateId);
}
