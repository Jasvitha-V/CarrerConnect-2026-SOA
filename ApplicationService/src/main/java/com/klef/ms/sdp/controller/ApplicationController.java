
package com.klef.ms.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import com.klef.ms.sdp.entity.Application;
import com.klef.ms.sdp.dto.ProfileResponse;
import com.klef.ms.sdp.service.ApplicationService;

@RestController
public class ApplicationController
{
    @Autowired
    private ApplicationService applicationService;

    // HOME
    @GetMapping("/")
    public String home()
    {
        return "Application Service is running";
    }

    // CREATE APPLICATION
    @PostMapping("/create")
    public Application createApplication(
            @RequestBody Application application)
    {
        return applicationService.createApplication(application);
    }

    // GET ALL APPLICATIONS
    @GetMapping("/displayall")
    public List<Application> getAllApplications()
    {
        return applicationService.getAllApplications();
    }

    // GET APPLICATION BY ID
    @GetMapping("/display/{id}")
    public Application getApplicationById(
            @PathVariable("id") Long id)
    {
        return applicationService.getApplicationById(id);
    }

    // GET APPLICATIONS BY CANDIDATE ID
    @GetMapping("/displaybycandidate/{candidateId}")
    public List<Application> getApplicationsByCandidateId(
            @PathVariable("candidateId") Long candidateId)
    {
        return applicationService.getApplicationsByCandidateId(candidateId);
    }

    // UPDATE APPLICATION
    @PutMapping("/update/{id}")
    public Application updateApplication(
            @PathVariable("id") Long id,
            @RequestBody Application application)
    {
        return applicationService.updateApplication(id, application);
    }

    // DELETE APPLICATION
    @DeleteMapping("/delete/{id}")
    public String deleteApplication(
            @PathVariable("id") Long id)
    {
        return applicationService.deleteApplication(id);
    }

    // FEIGN CLIENT - GET CANDIDATE PROFILE FROM PROFILESERVICE
    @GetMapping("/candidate/profile/{candidateId}")
    public ProfileResponse getCandidateProfile(
            @PathVariable("candidateId") Long candidateId,
            @RequestHeader("Authorization") String authorization)
    {
        return applicationService.getCandidateProfile(
                candidateId,
                authorization);
    }
}
