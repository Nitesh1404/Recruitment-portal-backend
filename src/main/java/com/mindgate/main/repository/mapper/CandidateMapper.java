package com.mindgate.main.repository.mapper;

import com.mindgate.main.domain.Candidate;
import com.mindgate.main.dto.CandidateDto;

public class CandidateMapper {
	public CandidateMapper() {
        // TODO Auto-generated constructor stub
    }
    
    public static Candidate mapToCandidate(CandidateDto candidateDto , Candidate candidateDomain) {
        candidateDomain.setCandidateId(candidateDto.getCandidateId());
        candidateDomain.setCandidateName(candidateDto.getCandidateName());
        candidateDomain.setEmail(candidateDto.getEmail());
        candidateDomain.setPhoneNumber(candidateDto.getPhoneNumber());
        candidateDomain.setSkill1(candidateDto.getSkill1());
        candidateDomain.setSkill2(candidateDto.getSkill2());
        candidateDomain.setSkill3(candidateDto.getSkill3());
        candidateDomain.setSkill4(candidateDto.getSkill4());
        candidateDomain.setGraduationStream(candidateDto.getGraduationStream());
        candidateDomain.setPostGraduationStream(candidateDto.getPostgradutationStream());
        candidateDomain.setGraduationPassingYear(candidateDto.getGraduationPassingYear());
        candidateDomain.setPostGraduationPassingYear(candidateDto.getPostGraduationPassingYear());
        candidateDomain.setExperience(candidateDto.getExperience());
        candidateDomain.setSscPercentage(candidateDto.getSscPercentage());
        candidateDomain.setHscPercentage(candidateDto.getHscPercentage());
        candidateDomain.setGraduationCGPA(candidateDto.getGraduationCGPA());
        candidateDomain.setPostGraduationCGPA(candidateDto.getPostgraduationCGPA());
        
        
        return  candidateDomain;
    }
    
    public static CandidateDto mapToCandidateDto(CandidateDto candidateDto , Candidate candidateDomain) {
        candidateDto.setCandidateId(candidateDomain.getCandidateId());
        candidateDto.setCandidateName(candidateDomain.getCandidateName());
        candidateDto.setEmail(candidateDomain.getEmail());
        candidateDto.setPhoneNumber(candidateDomain.getPhoneNumber());
        candidateDto.setSkill1(candidateDomain.getSkill1());
        candidateDto.setSkill2(candidateDomain.getSkill2());
        candidateDto.setSkill3(candidateDomain.getSkill3());
        candidateDto.setSkill4(candidateDomain.getSkill4());
        candidateDto.setGraduationStream(candidateDomain.getGraduationStream());
        candidateDto.setPostgradutationStream(candidateDomain.getPostGraduationStream());
        candidateDto.setGraduationPassingYear(candidateDomain.getGraduationPassingYear());
        candidateDto.setPostGraduationPassingYear(candidateDomain.getPostGraduationPassingYear());
        candidateDto.setExperience(candidateDomain.getExperience());
        candidateDto.setSscPercentage(candidateDomain.getSscPercentage());
        candidateDto.setHscPercentage(candidateDomain.getHscPercentage());
        candidateDto.setGraduationCGPA(candidateDomain.getGraduationCGPA());
        candidateDto.setPostgraduationCGPA(candidateDomain.getPostGraduationCGPA());
        
        return  candidateDto;
    }
}
