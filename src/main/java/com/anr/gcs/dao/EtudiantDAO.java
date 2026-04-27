package com.anr.gcs.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anr.gcs.entities.Etudiant;

public interface EtudiantDAO extends JpaRepository<Etudiant, Long> {

}
