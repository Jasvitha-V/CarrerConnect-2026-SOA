package com.klef.ms.sdp.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ApplicationRequest
{
    @NotNull(message = "Job ID cannot be null")
    private Long jobId;

    @NotNull(message = "User ID cannot be null")
    private Long candidateId;

    @NotNull(message = "Status cannot be null")
    private String status;
}