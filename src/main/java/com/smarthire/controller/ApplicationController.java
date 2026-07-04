package com.smarthire.controller;
import com.smarthire.dto.*;
import com.smarthire.entity.Application;
import com.smarthire.service.ApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {
    private final ApplicationService applicationService;

    // CANDIDATE - apply for a job
    @PostMapping("/apply")
    public ResponseEntity<ApiResponse<Application>> applyForJob(
            @Valid @RequestBody ApplicationRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        Application app = applicationService.applyForJob(request, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Applied successfully!", app));
    }

    // CANDIDATE - get my applications
    @GetMapping("/my-applications")
    public ResponseEntity<ApiResponse<List<Application>>> getMyApplications(
            @AuthenticationPrincipal UserDetails userDetails) {
        List<Application> apps = applicationService.getMyApplications(userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Your applications", apps));
    }

    // CANDIDATE - withdraw application
    @DeleteMapping("/{id}/withdraw")
    public ResponseEntity<ApiResponse<String>> withdrawApplication(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        String msg = applicationService.withdrawApplication(id, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success(msg, null));
    }

    // RECRUITER - get applications for a job
    @GetMapping("/job/{jobId}")
    public ResponseEntity<ApiResponse<List<Application>>> getApplicationsForJob(
            @PathVariable Long jobId,
            @AuthenticationPrincipal UserDetails userDetails) {
        List<Application> apps = applicationService.getApplicationsForJob(jobId, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Applications for job", apps));
    }

    // RECRUITER - update application status
    @PutMapping("/{id}/status")
    public ResponseEntity<ApiResponse<Application>> updateStatus(
            @PathVariable Long id,
            @RequestParam Application.ApplicationStatus status,
            @AuthenticationPrincipal UserDetails userDetails) {
        Application app = applicationService.updateApplicationStatus(id, status, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Status updated to: " + status, app));
    }
}
