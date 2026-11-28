
package com.klef.ms.sdp.dto;

import java.util.List;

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

    public ProfileResponse()
    {
    }

    public Long getCandidateId()
    {
        return candidateId;
    }

    public void setCandidateId(Long candidateId)
    {
        this.candidateId = candidateId;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public String getPhone()
    {
        return phone;
    }

    public void setPhone(String phone)
    {
        this.phone = phone;
    }

    public String getLocation()
    {
        return location;
    }

    public void setLocation(String location)
    {
        this.location = location;
    }

    public List<String> getSkills()
    {
        return skills;
    }

    public void setSkills(List<String> skills)
    {
        this.skills = skills;
    }

    public String getExperience()
    {
        return experience;
    }

    public void setExperience(String experience)
    {
        this.experience = experience;
    }

    public List<String> getEducation()
    {
        return education;
    }

    public void setEducation(List<String> education)
    {
        this.education = education;
    }

    public List<String> getProjects()
    {
        return projects;
    }

    public void setProjects(List<String> projects)
    {
        this.projects = projects;
    }

    public List<String> getCertifications()
    {
        return certifications;
    }

    public void setCertifications(List<String> certifications)
    {
        this.certifications = certifications;
    }

    public String getResumeUrl()
    {
        return resumeUrl;
    }

    public void setResumeUrl(String resumeUrl)
    {
        this.resumeUrl = resumeUrl;
    }
}
