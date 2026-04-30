package com.anr.gcs.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.anr.gcs.entities.Participation;

public interface ParticipationDAO extends JpaRepository<Participation, Long>{
	
	@Query("SELECT p FROM Participation p WHERE p.cours.id=:id")
	List<Participation> findAllParticipationsByCours(@Param("id") Long id);
}
