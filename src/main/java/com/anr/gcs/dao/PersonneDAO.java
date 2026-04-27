package com.anr.gcs.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anr.gcs.entities.Personne;

public interface PersonneDAO extends JpaRepository<Personne, Long> {

}
