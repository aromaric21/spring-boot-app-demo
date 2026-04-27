package com.anr.gcs;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.anr.gcs.dao.CoursDAO;
import com.anr.gcs.dao.EnseignantDAO;
import com.anr.gcs.dao.EtudiantDAO;
import com.anr.gcs.entities.Cours;
import com.anr.gcs.entities.Enseignant;
import com.anr.gcs.entities.Etudiant;

@SpringBootApplication
public class GcsApplication implements CommandLineRunner{

	@Autowired
	private EnseignantDAO enseignantDAO;
	
	@Autowired
	private EtudiantDAO etudiantDAO;
	
	@Autowired
	private CoursDAO coursDAO;
	
	public static void main(String[] args) {
		SpringApplication.run(GcsApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Enseignant e= new Enseignant();
		e.setNom("ADJEI OI");
		e.setEmail("adjei@gmail.com");
		e.setTelephone("0747061012");
		e.setFonction("Consultant Spring Boot");
		
		Enseignant result = enseignantDAO.save(e);
		
		Etudiant et = new Etudiant();
		et.setNom("PAMELA");
		et.setEmail("pami@gmail.com");
		et.setTelephone("0102355802");
		et.setMatricule("etud2026-01");
		
		etudiantDAO.save(et);
		
		Cours c= new Cours();
		c.setIntitule("Spring Boot");
		c.setDebut(new Date());
		c.setDuree(2);
		c.setEnseignant(result);
		
		coursDAO.save(c);
		
	}

}
