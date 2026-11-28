
package com.klef.ms.sdp.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.client.ProfileClient;
import com.klef.ms.sdp.dto.ProfileResponse;
import com.klef.ms.sdp.entity.Application;
import com.klef.ms.sdp.repository.ApplicationRepository;

@Service
public class ApplicationServiceImpl implements ApplicationService
{
    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private ProfileClient profileClient;

    // CREATE APPLICATION
    @Override
    public Application createApplication(Application application)
    {
        application.setCreatedAt(LocalDateTime.now());

        return applicationRepository.save(application);
    }

    // GET ALL APPLICATIONS
    @Override
    public List<Application> getAllApplications()
    {
        return applicationRepository.findAll();
    }

    // GET APPLICATION BY ID
    @Override
    public Application getApplicationById(Long id)
    {
        return applicationRepository.findById(id).orElse(null);
    }

    // GET APPLICATIONS BY CANDIDATE ID
    @Override
    public List<Application> getApplicationsByCandidateId(Long candidateId)
    {
        return applicationRepository.findByCandidateId(candidateId);
    }

    // UPDATE APPLICATION
    @Override
    public Application updateApplication(
            Long id,
            Application application)
    {
        Application existingApplication =
                applicationRepository.findById(id).orElse(null);

        if (existingApplication != null)
        {
            existingApplication.setJobId(application.getJobId());
            existingApplication.setCandidateId(application.getCandidateId());
            existingApplication.setStatus(application.getStatus());

            return applicationRepository.save(existingApplication);
        }

        return null;
    }

    // DELETE APPLICATION
    @Override
    public String deleteApplication(Long id)
    {
        Application existingApplication =
                applicationRepository.findById(id).orElse(null);

        if (existingApplication != null)
        {
            applicationRepository.deleteById(id);

            return "Application deleted successfully";
        }

        return "Application not found";
    }

    // FEIGN CLIENT - GET CANDIDATE PROFILE
    @Override
    public ProfileResponse getCandidateProfile(
            Long candidateId,
            String authorization)
    {
        return profileClient.getCandidateById(
                candidateId,
                authorization);
    }
}
