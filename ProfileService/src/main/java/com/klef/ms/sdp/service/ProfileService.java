package com.klef.ms.sdp.service;

import java.util.List;

import org.springframework.security.core.userdetails.UserDetails;

import com.klef.ms.sdp.dto.ApplicationResponse;
import com.klef.ms.sdp.dto.JobResponse;
import com.klef.ms.sdp.dto.LoginRequest;
import com.klef.ms.sdp.dto.ProfileRequest;
import com.klef.ms.sdp.dto.ProfileResponse;

public interface ProfileService
{
    ProfileResponse saveProfile(ProfileRequest request);

    List<ProfileResponse> getAllProfiles();

    ProfileResponse getProfileById(Long candidateId);

    ProfileResponse updateProfile(
            Long candidateId,
            ProfileRequest request);

    void deleteProfile(Long candidateId);

    List<ProfileResponse> searchProfilesBySkills(String skills);

    List<ProfileResponse> searchProfilesByLocation(String location);

    List<ProfileResponse> searchProfilesByExperience(String experience);

    List<ProfileResponse> searchProfilesByEducation(String education);

    List<ApplicationResponse> getApplicationsByCandidateId(
            Long candidateId);

    ProfileResponse profileLogin(LoginRequest request);

    UserDetails loadUserByUsername(String username);
    
    List<JobResponse> displayAllJobs();
}