package com.smarthire.dto;
import jakarta.validation.constraints.*;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class ApplicationRequest {
    @NotNull(message = "Job ID cannot be empty") private Long jobId;
    private String coverLetter;
}
