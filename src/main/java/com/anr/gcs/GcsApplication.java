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
		Cours cours= coursDAO.findById(1L).get();
		if(cours !=null) {
			cours.setIntitule("Rattrappage en Maths");
			cours.setRemarque("Nous avons abordé le théorème de Pythagore");
			coursDAO.save(cours);
		}
		
		
	}

}
