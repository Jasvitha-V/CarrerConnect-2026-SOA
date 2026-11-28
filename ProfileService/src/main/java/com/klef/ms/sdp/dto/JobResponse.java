package com.klef.ms.sdp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class JobResponse
{
    private Long id;

    private Long candidateId;

    private Long applicationId;

    private String title;

    private String description;

    private String company;

    private String location;

    private String skills;

    private Double salary;
}