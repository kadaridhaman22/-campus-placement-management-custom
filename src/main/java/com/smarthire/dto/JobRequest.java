package com.smarthire.dto;
import com.smarthire.entity.Job;
import jakarta.validation.constraints.*;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class JobRequest {
    @NotBlank(message = "Job title cannot be empty") private String title;
    @NotBlank(message = "Company cannot be empty") private String company;
    @NotBlank(message = "Location cannot be empty") private String location;
    @NotBlank(message = "Description cannot be empty") private String description;
    @NotBlank(message = "Required skills cannot be empty") private String requiredSkills;
    private Double salaryMin;
    private Double salaryMax;
    private Job.JobType jobType;
    private Job.ExperienceLevel experienceLevel;
}
