
package com.klef.ms.sdp.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import com.klef.ms.sdp.dto.ProfileResponse;

@FeignClient(name = "ProfileService")
public interface ProfileClient
{
    @GetMapping("/profile/display/{candidateId}")
    ProfileResponse getCandidateById(
            @PathVariable("candidateId") Long candidateId,
            @RequestHeader("Authorization") String authorization
    );
}
