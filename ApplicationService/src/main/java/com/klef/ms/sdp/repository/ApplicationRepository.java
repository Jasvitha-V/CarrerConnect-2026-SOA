package com.klef.ms.sdp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import com.klef.ms.sdp.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> 
{
	List<Application> findByCandidateId(Long candidateId);

}