package com.anr.gcs.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.anr.gcs.entities.Cours;

public interface CoursDAO extends JpaRepository<Cours, Long> {

	@Query("SELECT c FROM Cours c where c.enseignant.id =: idE")
	List<Cours> tousLesCoursParEnseignant(@Param("idE") long idEnseignant);
	
}
