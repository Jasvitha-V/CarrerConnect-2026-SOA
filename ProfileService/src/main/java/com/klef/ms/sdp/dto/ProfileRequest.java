package com.klef.ms.sdp.dto;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class ProfileRequest
{
    @NotNull(message = "Candidate ID is required")
    private Long candidateId;

    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Invalid Email")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    @Pattern(
        regexp = "^[6-9]\\d{9}$",
        message = "Invalid Phone Number"
    )
    @NotBlank(message = "Phone number is required")
    private String phone;

    private String location;

    private List<String> skills;

    private String experience;

    private List<String> education;

    private List<String> projects;

    private List<String> certifications;

    private String resumeUrl;

    private String linkedinUrl;

    @NotBlank(message = "Role is required")
    @Pattern(
        regexp = "CANDIDATE|RECRUITER|ADMIN",
        message = "Role must be CANDIDATE, RECRUITER or ADMIN"
    )
    @Schema(
        description = "User role",
        allowableValues = {"CANDIDATE", "RECRUITER", "ADMIN"},
        example = "CANDIDATE"
    )
    private String role;
}