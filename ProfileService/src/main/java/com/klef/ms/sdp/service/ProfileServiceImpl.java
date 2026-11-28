package com.klef.ms.sdp.service;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.client.ApplicationClient;
import com.klef.ms.sdp.client.JobClient;

import com.klef.ms.sdp.dto.ApplicationResponse;
import com.klef.ms.sdp.dto.JobResponse;
import com.klef.ms.sdp.dto.LoginRequest;
import com.klef.ms.sdp.dto.ProfileRequest;
import com.klef.ms.sdp.dto.ProfileResponse;

import com.klef.ms.sdp.entity.Profile;

import com.klef.ms.sdp.exception.UnauthorizedException;

import com.klef.ms.sdp.repository.ProfileRepository;

import com.klef.ms.sdp.security.JwtUtil;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class ProfileServiceImpl implements ProfileService
{
    @Autowired
    private ProfileRepository repository;

    @Autowired
    private ApplicationClient applicationClient;

    @Autowired
    private JobClient jobClient;

    // JWT
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;


    // SAVE PROFILE
    @Override
    public ProfileResponse saveProfile(ProfileRequest request)
    {
        validateProfileByRole(request);

        Profile profile = Profile.builder()
                .candidateId(request.getCandidateId())
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .location(request.getLocation())
                .skills(joinList(request.getSkills()))
                .experience(request.getExperience())
                .education(joinList(request.getEducation()))
                .projects(joinList(request.getProjects()))
                .certifications(joinList(request.getCertifications()))
                .resumeUrl(request.getResumeUrl())
                .linkedinUrl(request.getLinkedinUrl())
                .role(request.getRole())
                .build();

        Profile savedProfile = repository.save(profile);

        return mapToResponse(savedProfile);
    }


    // GET ALL PROFILES
    @Override
    public List<ProfileResponse> getAllProfiles()
    {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }


    // GET PROFILE BY ID
    @Override
    public ProfileResponse getProfileById(Long candidateId)
    {
        Profile profile = repository.findById(candidateId)
                .orElse(null);

        if (profile == null)
        {
            return null;
        }

        return mapToResponse(profile);
    }


    // UPDATE PROFILE
    @Override
    public ProfileResponse updateProfile(
            Long candidateId,
            ProfileRequest request)
    {
        validateProfileByRole(request);

        Profile profile = repository.findById(candidateId)
                .orElse(null);

        if (profile == null)
        {
            return null;
        }

        profile.setName(request.getName());
        profile.setEmail(request.getEmail());

        profile.setPassword(
                passwordEncoder.encode(request.getPassword()));

        profile.setPhone(request.getPhone());
        profile.setLocation(request.getLocation());
        profile.setSkills(joinList(request.getSkills()));
        profile.setExperience(request.getExperience());
        profile.setEducation(joinList(request.getEducation()));
        profile.setProjects(joinList(request.getProjects()));
        profile.setCertifications(joinList(request.getCertifications()));
        profile.setResumeUrl(request.getResumeUrl());
        profile.setLinkedinUrl(request.getLinkedinUrl());
        profile.setRole(request.getRole());

        Profile updatedProfile = repository.save(profile);

        return mapToResponse(updatedProfile);
    }


    // DELETE PROFILE
    @Override
    public void deleteProfile(Long candidateId)
    {
        Profile profile = repository.findById(candidateId)
                .orElse(null);

        if (profile != null)
        {
            repository.delete(profile);
        }
    }


    // SEARCH PROFILE BY SKILLS
    @Override
    public List<ProfileResponse> searchProfilesBySkills(String skills)
    {
        return repository.findBySkillsContaining(skills)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }


    // SEARCH PROFILE BY LOCATION
    @Override
    public List<ProfileResponse> searchProfilesByLocation(String location)
    {
        return repository.findByLocationContaining(location)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }


    // SEARCH PROFILE BY EXPERIENCE
    @Override
    public List<ProfileResponse> searchProfilesByExperience(
            String experience)
    {
        return repository.findByExperienceContaining(experience)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }


    // SEARCH PROFILE BY EDUCATION
    @Override
    public List<ProfileResponse> searchProfilesByEducation(
            String education)
    {
        return repository.findByEducationContaining(education)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }


    // PROFILE -> APPLICATION SERVICE
    @Override
    public List<ApplicationResponse> getApplicationsByCandidateId(
            Long candidateId)
    {
        return applicationClient
                .getApplicationsByCandidateId(candidateId);
    }


    // JWT LOGIN
    @Override
    public ProfileResponse profileLogin(LoginRequest request)
    {
        Profile profile = repository
                .findByEmail(request.getEmail())
                .filter(foundProfile ->
                        passwordEncoder.matches(
                                request.getPassword(),
                                foundProfile.getPassword()))
                .orElseThrow(() ->
                        new UnauthorizedException(
                                "Invalid Email or Password"));

        UserDetails userDetails =
                loadUserByUsername(profile.getEmail());

        String token =
                jwtUtil.generateToken(userDetails);

        return mapToResponseWithToken(
                profile,
                token);
    }


    // JWT USER DETAILS
    @Override
    public UserDetails loadUserByUsername(String username)
    {
        Profile profile = repository
                .findByEmail(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "Profile not found with email: "
                                + username));

        return org.springframework.security.core.userdetails.User
                .withUsername(profile.getEmail())
                .password(profile.getPassword())
                .authorities(
                        new SimpleGrantedAuthority(
                                "ROLE_" + profile.getRole()))
                .build();
    }


    // ROLE BASED PROFILE VALIDATION
    private void validateProfileByRole(ProfileRequest request)
    {
        if ("CANDIDATE".equals(request.getRole()))
        {
            if (request.getLocation() == null
                    || request.getLocation().isBlank())
            {
                throw new IllegalArgumentException(
                        "Location is required for CANDIDATE");
            }

            if (request.getSkills() == null
                    || request.getSkills().isEmpty())
            {
                throw new IllegalArgumentException(
                        "Skills are required for CANDIDATE");
            }

            if (request.getExperience() == null
                    || request.getExperience().isBlank())
            {
                throw new IllegalArgumentException(
                        "Experience is required for CANDIDATE");
            }

            if (request.getEducation() == null
                    || request.getEducation().isEmpty())
            {
                throw new IllegalArgumentException(
                        "Education is required for CANDIDATE");
            }

            if (request.getProjects() == null
                    || request.getProjects().isEmpty())
            {
                throw new IllegalArgumentException(
                        "Projects are required for CANDIDATE");
            }

            if (request.getCertifications() == null
                    || request.getCertifications().isEmpty())
            {
                throw new IllegalArgumentException(
                        "Certifications are required for CANDIDATE");
            }

            if (request.getResumeUrl() == null
                    || request.getResumeUrl().isBlank())
            {
                throw new IllegalArgumentException(
                        "Resume URL is required for CANDIDATE");
            }

            if (request.getLinkedinUrl() == null
                    || request.getLinkedinUrl().isBlank())
            {
                throw new IllegalArgumentException(
                        "LinkedIn URL is required for CANDIDATE");
            }
        }
    }


    // HANDLE EMPTY LISTS
    private String joinList(List<String> list)
    {
        if (list == null || list.isEmpty())
        {
            return null;
        }

        return String.join(", ", list);
    }


    // MAP PROFILE TO RESPONSE
    private ProfileResponse mapToResponse(Profile profile)
    {
        return ProfileResponse.builder()
                .candidateId(profile.getCandidateId())
                .name(profile.getName())
                .email(profile.getEmail())
                .phone(profile.getPhone())
                .location(profile.getLocation())
                .skills(
                        convertToList(
                                profile.getSkills()))
                .experience(profile.getExperience())
                .education(
                        convertToList(
                                profile.getEducation()))
                .projects(
                        convertToList(
                                profile.getProjects()))
                .certifications(
                        convertToList(
                                profile.getCertifications()))
                .resumeUrl(profile.getResumeUrl())
                .linkedinUrl(profile.getLinkedinUrl())
                .build();
    }


    // RESPONSE WITH JWT TOKEN
    private ProfileResponse mapToResponseWithToken(
            Profile profile,
            String token)
    {
        return ProfileResponse.builder()
                .candidateId(profile.getCandidateId())
                .name(profile.getName())
                .email(profile.getEmail())
                .phone(profile.getPhone())
                .location(profile.getLocation())
                .skills(
                        convertToList(
                                profile.getSkills()))
                .experience(profile.getExperience())
                .education(
                        convertToList(
                                profile.getEducation()))
                .projects(
                        convertToList(
                                profile.getProjects()))
                .certifications(
                        convertToList(
                                profile.getCertifications()))
                .resumeUrl(profile.getResumeUrl())
                .linkedinUrl(profile.getLinkedinUrl())
                .token(token)
                .build();
    }


    // CONVERT STRING TO LIST
    private List<String> convertToList(String value)
    {
        if (value == null || value.isBlank())
        {
            return List.of();
        }

        return Arrays.stream(value.split(","))
                .map(String::trim)
                .collect(Collectors.toList());
    }


    // JOB SERVICE - CIRCUIT BREAKER
    @Override
    @CircuitBreaker(
            name = "JobService",
            fallbackMethod = "JobServiceFallback"
    )
    public List<JobResponse> displayAllJobs()
    {
        List<JobResponse> jobs = jobClient.getAllJobs();

        System.out.println("Job data received successfully:");
        System.out.println(jobs);

        return jobs;
    }


    // JOB SERVICE FALLBACK
    public List<JobResponse> JobServiceFallback(Throwable throwable)
    {
        System.out.println("================================");
        System.out.println("Job Service is unavailable!");
        System.out.println("Circuit Breaker Fallback executed.");
        System.out.println("================================");

        return Collections.emptyList();
    }

}