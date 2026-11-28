package com.klef.ms.sdp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "profiles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Profile
{
    @Id
    @Column(nullable = false)
    private Long candidateId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    // JWT
    @Column(nullable = false)
    private String password;

    // JWT
    @Column(nullable = false)
    private String role;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = true)
    private String location;

    @Column(nullable = true)
    private String skills;

    @Column(nullable = true)
    private String experience;

    @Column(nullable = true)
    private String education;

    private String projects;

    private String certifications;

    @Column(nullable = true)
    private String resumeUrl;

    private String linkedinUrl;
}