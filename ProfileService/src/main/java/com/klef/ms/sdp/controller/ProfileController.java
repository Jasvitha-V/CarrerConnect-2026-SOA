package com.klef.ms.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.klef.ms.sdp.dto.ApplicationResponse;
import com.klef.ms.sdp.dto.JobResponse;
import com.klef.ms.sdp.dto.LoginRequest;
import com.klef.ms.sdp.dto.ProfileRequest;
import com.klef.ms.sdp.dto.ProfileResponse;
import com.klef.ms.sdp.service.ProfileService;

import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Validated
@RequestMapping("/profile")
@CrossOrigin("*")
@Tag(name = "Profile Service", description = "APIs for managing candidate profiles")
public class ProfileController
{
    @Autowired
    private ProfileService service;

    @Operation(
        summary = "Home",
        description = "Displays the welcome message of the Profile Service"
    )
    @GetMapping("/")
    public String home()
    {
        return "Profile Service Project";
    }

    @Operation(
        summary = "Add Profile",
        description = "Creates a new candidate profile with personal details, skills, education, experience and other information"
    )
    @PostMapping("/add")
    public ResponseEntity<ProfileResponse> saveProfile(
            @Valid @RequestBody ProfileRequest request)
    {
        return new ResponseEntity<>(
                service.saveProfile(request),
                HttpStatus.CREATED);
    }

    @Operation(
        summary = "Display All Profiles",
        description = "Retrieves the list of all registered candidate profiles. Accessible only to Admin"
    )
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/displayall")
    public ResponseEntity<List<ProfileResponse>> getAllProfiles()
    {
        return ResponseEntity.ok(
                service.getAllProfiles());
    }

    @Operation(
        summary = "Display Profile By Candidate ID",
        description = "Retrieves the details of a particular candidate using the candidate ID"
    )
    @PreAuthorize("hasAnyRole('ADMIN','CANDIDATE','RECRUITER')")
    @GetMapping("/display/{candidateId}")
    public ResponseEntity<ProfileResponse> getProfileById(
            @PathVariable Long candidateId)
    {
        return ResponseEntity.ok(
                service.getProfileById(candidateId));
    }

    @Operation(
        summary = "Update Profile",
        description = "Updates an existing candidate profile using the candidate ID and the provided profile details"
    )
    @PreAuthorize("hasAnyRole('ADMIN','CANDIDATE','RECRUITER')")
    @PutMapping("/update/{candidateId}")
    public ResponseEntity<ProfileResponse> updateProfile(
            @PathVariable Long candidateId,
            @Valid @RequestBody ProfileRequest request)
    {
        return ResponseEntity.ok(
                service.updateProfile(
                        candidateId,
                        request));
    }

    @Operation(
        summary = "Delete Profile",
        description = "Deletes a candidate profile permanently using the candidate ID. Accessible only to Admin"
    )
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/delete/{candidateId}")
    public ResponseEntity<String> deleteProfile(
            @PathVariable Long candidateId)
    {
        service.deleteProfile(candidateId);

        return ResponseEntity.ok(
                "Profile deleted successfully.");
    }

    @Operation(
        summary = "Search Profiles By Skills",
        description = "Searches candidate profiles based on their technical or professional skills"
    )
    @PreAuthorize("hasAnyRole('ADMIN','RECRUITER')")
    @GetMapping("/search/skills/{skills}")
    public ResponseEntity<List<ProfileResponse>> searchProfilesBySkills(
            @PathVariable String skills)
    {
        return ResponseEntity.ok(
                service.searchProfilesBySkills(skills));
    }

    @Operation(
        summary = "Search Profiles By Location",
        description = "Retrieves candidate profiles based on their specified location"
    )
    @PreAuthorize("hasAnyRole('ADMIN','RECRUITER')")
    @GetMapping("/search/location/{location}")
    public ResponseEntity<List<ProfileResponse>> searchProfilesByLocation(
            @PathVariable String location)
    {
        return ResponseEntity.ok(
                service.searchProfilesByLocation(location));
    }

    @Operation(
        summary = "Search Profiles By Experience",
        description = "Searches candidate profiles based on their professional experience"
    )
    @PreAuthorize("hasAnyRole('ADMIN','RECRUITER')")
    @GetMapping("/search/experience/{experience}")
    public ResponseEntity<List<ProfileResponse>> searchProfilesByExperience(
            @PathVariable String experience)
    {
        return ResponseEntity.ok(
                service.searchProfilesByExperience(experience));
    }

    @Operation(
        summary = "Search Profiles By Education",
        description = "Retrieves candidate profiles based on their educational qualifications"
    )
    @PreAuthorize("hasAnyRole('ADMIN','RECRUITER')")
    @GetMapping("/search/education/{education}")
    public ResponseEntity<List<ProfileResponse>> searchProfilesByEducation(
            @PathVariable String education)
    {
        return ResponseEntity.ok(
                service.searchProfilesByEducation(education));
    }

    @Operation(
        summary = "Display Applications By Candidate ID",
        description = "Retrieves all job applications submitted by a particular candidate using the candidate ID"
    )
    @PreAuthorize("hasAnyRole('ADMIN','CANDIDATE','RECRUITER')")
    @GetMapping("/applications/{candidateId}")
    public ResponseEntity<List<ApplicationResponse>> getApplicationsByCandidateId(
            @PathVariable Long candidateId)
    {
        return ResponseEntity.ok(
                service.getApplicationsByCandidateId(candidateId));
    }

    @Operation(
        summary = "Display All Jobs",
        description = "Retrieves all available job postings from the Job Service"
    )
    @GetMapping("/displayalljobs")
    public ResponseEntity<List<JobResponse>> displayAllJobs()
    {
        return ResponseEntity.ok(
                service.displayAllJobs());
    }

    @Operation(
        summary = "Profile Login",
        description = "Authenticates a candidate or user using login credentials and returns the profile details with a JWT token"
    )
    @PostMapping("/login")
    public ResponseEntity<ProfileResponse> profileLogin(
            @Valid @RequestBody LoginRequest request)
    {
        ProfileResponse response =
                service.profileLogin(request);

        return ResponseEntity.ok(response);
    }
}
