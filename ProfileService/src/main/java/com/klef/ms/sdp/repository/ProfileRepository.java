package com.klef.ms.sdp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.ms.sdp.entity.Profile;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long>
{
    Optional<Profile> findByEmail(String email);

    List<Profile> findBySkillsContaining(String skill);

    List<Profile> findByLocationContaining(String location);

    List<Profile> findByExperienceContaining(String experience);

    List<Profile> findByEducationContaining(String education);
}