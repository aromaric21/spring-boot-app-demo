package com.anr.gcs.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anr.gcs.entities.Enseignant;

public interface EnseignantDAO extends JpaRepository<Enseignant, Long> {

	List<Enseignant> findAllByNom(String nom);
	Optional<Enseignant> findByName(String nom);
}
