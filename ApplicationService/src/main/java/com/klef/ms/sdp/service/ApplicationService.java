
package com.klef.ms.sdp.service;

import java.util.List;

import com.klef.ms.sdp.entity.Application;
import com.klef.ms.sdp.dto.ProfileResponse;

public interface ApplicationService
{
    Application createApplication(Application application);

    List<Application> getAllApplications();

    Application getApplicationById(Long id);

    Application updateApplication(Long id, Application application);

    String deleteApplication(Long id);

    List<Application> getApplicationsByCandidateId(Long candidateId);

    // FEIGN CLIENT - GET CANDIDATE PROFILE
    ProfileResponse getCandidateProfile(
            Long candidateId,
            String authorization);
}
