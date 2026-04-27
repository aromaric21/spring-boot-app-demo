package com.anr.gcs.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anr.gcs.entities.Enseignant;

public interface EnseignantDAO extends JpaRepository<Enseignant, Long> {

	
}
