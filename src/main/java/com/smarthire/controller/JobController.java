package com.smarthire.controller;
import com.smarthire.dto.*;
import com.smarthire.entity.Job;
import com.smarthire.service.JobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {
    private final JobService jobService;

    // PUBLIC - anyone can see all jobs
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<Page<Job>>> getAllJobs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "postedAt") String sortBy) {
        Page<Job> jobs = jobService.getAllJobs(page, size, sortBy);
        return ResponseEntity.ok(ApiResponse.success("Jobs fetched successfully", jobs));
    }

    // PUBLIC - anyone can search jobs
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<Job>>> searchJobs(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) Job.JobType jobType,
            @RequestParam(required = false) Job.ExperienceLevel experienceLevel,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<Job> jobs = jobService.searchJobs(keyword, location, jobType, experienceLevel, page, size);
        return ResponseEntity.ok(ApiResponse.success("Search results fetched", jobs));
    }

    // PUBLIC - anyone can view job details
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Job>> getJobById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("Job fetched successfully", jobService.getJobById(id)));
    }

    // RECRUITER ONLY - post a job
    @PostMapping("/post")
    public ResponseEntity<ApiResponse<Job>> postJob(
            @Valid @RequestBody JobRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        Job job = jobService.postJob(request, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Job posted successfully!", job));
    }

    // RECRUITER ONLY - update job
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Job>> updateJob(
            @PathVariable Long id,
            @Valid @RequestBody JobRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        Job job = jobService.updateJob(id, request, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Job updated successfully!", job));
    }

    // RECRUITER ONLY - delete job
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteJob(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        String msg = jobService.deleteJob(id, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success(msg, null));
    }

    // RECRUITER ONLY - get my posted jobs
    @GetMapping("/my-jobs")
    public ResponseEntity<ApiResponse<List<Job>>> getMyJobs(
            @AuthenticationPrincipal UserDetails userDetails) {
        List<Job> jobs = jobService.getMyPostedJobs(userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Your posted jobs", jobs));
    }
}
