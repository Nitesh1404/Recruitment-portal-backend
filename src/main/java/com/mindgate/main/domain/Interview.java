package com.mindgate.main.domain;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Interview {
        private String interviewId;
        private String candidateId;
        private String jobId;
        private String interviewerId;
        private String interviewStatus;
        private LocalDate interviewDate;
        private String meetLink;
}
