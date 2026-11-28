package com.klef.ms.sdp.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import com.klef.ms.sdp.entity.Profile;
import com.klef.ms.sdp.repository.ProfileRepository;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class ProfileRepositoryTest {

    @Autowired
    private ProfileRepository repository;


    @Test
    void testFindAllProfiles() {

        List<Profile> profiles = repository.findAll();

        assertNotNull(profiles);
        assertFalse(profiles.isEmpty());

        System.out.println("Total Profiles: " + profiles.size());
    }


    @Test
    void testFindProfileById() {

        Optional<Profile> profile = repository.findById(101L);

        assertTrue(profile.isPresent());
        assertEquals(101L, profile.get().getCandidateId());

        System.out.println("Profile ID: " + profile.get().getCandidateId());
        System.out.println("Candidate ID: " + profile.get().getCandidateId());
        System.out.println("Name: " + profile.get().getName());
        System.out.println("Email: " + profile.get().getEmail());
    }


    @Test
    void testFindProfileByEmail() {

        Optional<Profile> profile =
                repository.findByEmail("rahul.kumar@gmail.com");

        assertTrue(profile.isPresent());

        assertEquals(
                "rahul.kumar@gmail.com",
                profile.get().getEmail()
        );

        System.out.println("Email: " + profile.get().getEmail());
        System.out.println("Name: " + profile.get().getName());
    }


    @Test
    void testFindProfileByInvalidEmail() {

        Optional<Profile> profile =
                repository.findByEmail("notfound@gmail.com");

        assertFalse(profile.isPresent());
    }


    @Test
    void testDatabaseConnection() {

        long count = repository.count();

        assertTrue(count >= 0);

        System.out.println(
                "Total Profiles in Database: " + count
        );
    }

    

    @Test
    void testTotalProfileCount() {

        long count = repository.count();

        System.out.println("Actual Profile Count: " + count);

        assertEquals(6L, count);
    }


    @Test
    void testFindProfilesBySkills() {

        List<Profile> profiles =
                repository.findBySkillsContaining("Java");

        assertNotNull(profiles);
        assertFalse(profiles.isEmpty());

        System.out.println(
                "Profiles with Java skills: " + profiles.size()
        );
    }


    @Test
    void testFindProfilesByLocation() {

        List<Profile> profiles =
                repository.findByLocationContaining("Hyderabad");

        assertNotNull(profiles);
        assertFalse(profiles.isEmpty());

        System.out.println(
                "Profiles in Hyderabad: " + profiles.size()
        );
    }


    @Test
    void testFindProfilesByExperience() {

        List<Profile> profiles =
                repository.findByExperienceContaining("2");

        assertNotNull(profiles);

        System.out.println(
                "Profiles matching experience: " + profiles.size()
        );
    }


    @Test
    void testFindProfilesByEducation() {

        List<Profile> profiles =
                repository.findByEducationContaining("B.Tech");

        assertNotNull(profiles);

        System.out.println(
                "Profiles matching education: " + profiles.size()
        );
    }
}