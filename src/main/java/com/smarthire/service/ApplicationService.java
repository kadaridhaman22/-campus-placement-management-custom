package com.smarthire.service;
import com.smarthire.dto.ApplicationRequest;
import com.smarthire.entity.*;
import com.smarthire.exception.*;
import com.smarthire.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationService {
    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    public Application applyForJob(ApplicationRequest request, String candidateEmail) {
        User candidate = userRepository.findByEmail(candidateEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found"));
        if (candidate.getRole() != User.Role.CANDIDATE) {
            throw new BadRequestException("Only candidates can apply for jobs!");
        }
        Job job = jobRepository.findById(request.getJobId())
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + request.getJobId()));
        if (!job.isActive()) {
            throw new BadRequestException("This job is no longer accepting applications!");
        }
        if (applicationRepository.existsByCandidateAndJob(candidate, job)) {
            throw new BadRequestException("You have already applied for this job!");
        }
        Application application = Application.builder()
                .job(job)
                .candidate(candidate)
                .coverLetter(request.getCoverLetter())
                .build();
        return applicationRepository.save(application);
    }

    public List<Application> getMyApplications(String candidateEmail) {
        User candidate = userRepository.findByEmail(candidateEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found"));
        return applicationRepository.findByCandidate(candidate);
    }

    public List<Application> getApplicationsForJob(Long jobId, String recruiterEmail) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));
        if (!job.getRecruiter().getEmail().equals(recruiterEmail)) {
            throw new BadRequestException("You can only view applications for your own jobs!");
        }
        return applicationRepository.findByJob(job);
    }

    public Application updateApplicationStatus(Long applicationId, Application.ApplicationStatus status, String recruiterEmail) {
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));
        if (!application.getJob().getRecruiter().getEmail().equals(recruiterEmail)) {
            throw new BadRequestException("You can only update applications for your own jobs!");
        }
        application.setStatus(status);
        return applicationRepository.save(application);
    }

    public String withdrawApplication(Long applicationId, String candidateEmail) {
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));
        if (!application.getCandidate().getEmail().equals(candidateEmail)) {
            throw new BadRequestException("You can only withdraw your own applications!");
        }
        applicationRepository.delete(application);
        return "Application withdrawn successfully!";
    }
}
