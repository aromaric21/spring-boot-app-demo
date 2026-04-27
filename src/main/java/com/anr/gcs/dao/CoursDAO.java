package com.anr.gcs.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anr.gcs.entities.Cours;

public interface CoursDAO extends JpaRepository<Cours, Long> {

}
