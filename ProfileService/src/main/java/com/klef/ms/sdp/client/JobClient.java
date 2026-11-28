package com.klef.ms.sdp.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.klef.ms.sdp.dto.JobResponse;

@FeignClient(name = "JobService")
public interface JobClient
{
    @GetMapping("/job/displayallbycandidate/{candidateId}")
    List<JobResponse> getJobsByCandidateId(
            @PathVariable Long candidateId);
    @GetMapping("/job/displayall")
    List<JobResponse> getAllJobs();
}