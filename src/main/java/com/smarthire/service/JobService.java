package com.smarthire.service;
import com.smarthire.dto.JobRequest;
import com.smarthire.entity.*;
import com.smarthire.exception.*;
import com.smarthire.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {
    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    public Job postJob(JobRequest request, String recruiterEmail) {
        User recruiter = userRepository.findByEmail(recruiterEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Recruiter not found"));
        if (recruiter.getRole() != User.Role.RECRUITER) {
            throw new BadRequestException("Only recruiters can post jobs!");
        }
        Job job = Job.builder()
                .title(request.getTitle())
                .company(request.getCompany())
                .location(request.getLocation())
                .description(request.getDescription())
                .requiredSkills(request.getRequiredSkills())
                .salaryMin(request.getSalaryMin())
                .salaryMax(request.getSalaryMax())
                .jobType(request.getJobType())
                .experienceLevel(request.getExperienceLevel())
                .recruiter(recruiter)
                .isActive(true)
                .build();
        return jobRepository.save(job);
    }

    public Page<Job> getAllJobs(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        return jobRepository.findByIsActiveTrue(pageable);
    }

    public Job getJobById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));
    }

    public Page<Job> searchJobs(String keyword, String location, Job.JobType jobType,
                                 Job.ExperienceLevel experienceLevel, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("postedAt").descending());
        return jobRepository.searchWithFilters(keyword, location, jobType, experienceLevel, pageable);
    }

    public Job updateJob(Long id, JobRequest request, String recruiterEmail) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));
        if (!job.getRecruiter().getEmail().equals(recruiterEmail)) {
            throw new BadRequestException("You can only update your own job postings!");
        }
        job.setTitle(request.getTitle());
        job.setCompany(request.getCompany());
        job.setLocation(request.getLocation());
        job.setDescription(request.getDescription());
        job.setRequiredSkills(request.getRequiredSkills());
        job.setSalaryMin(request.getSalaryMin());
        job.setSalaryMax(request.getSalaryMax());
        job.setJobType(request.getJobType());
        job.setExperienceLevel(request.getExperienceLevel());
        return jobRepository.save(job);
    }

    public String deleteJob(Long id, String recruiterEmail) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));
        if (!job.getRecruiter().getEmail().equals(recruiterEmail)) {
            throw new BadRequestException("You can only delete your own job postings!");
        }
        job.setActive(false);
        jobRepository.save(job);
        return "Job deleted successfully!";
    }

    public List<Job> getMyPostedJobs(String recruiterEmail) {
        User recruiter = userRepository.findByEmail(recruiterEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Recruiter not found"));
        return jobRepository.findByRecruiterAndIsActiveTrue(recruiter);
    }
}
