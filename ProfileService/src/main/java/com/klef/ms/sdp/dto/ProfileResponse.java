package com.klef.ms.sdp.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProfileResponse
{
    private Long candidateId;

    private String name;

    private String email;

    private String phone;

    private String location;

    private List<String> skills;

    private String experience;

    private List<String> education;

    private List<String> projects;

    private List<String> certifications;

    private String resumeUrl;

    private String linkedinUrl;
    
    private String token;
}