package com.klef.ms.job.dto;

import lombok.Data;

@Data
public class JobRequest
{

    private String title;

    private String description;

    private String company;

    private String location;

    private String skills;

    private Double salary;
}