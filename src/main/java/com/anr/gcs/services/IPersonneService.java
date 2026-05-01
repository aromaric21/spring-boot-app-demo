package com.anr.gcs.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.anr.gcs.entities.Enseignant;
import com.anr.gcs.entities.Etudiant;

@Service
public interface IPersonneService {
	
	Page<Enseignant> enseignants(int taille, int position);
	List<Enseignant> enseignants();
	Etudiant findEtudiant(long id);
	Enseignant findEnseignant(long id);
	Etudiant enregistrer(Etudiant etudiant);
	Enseignant enregistrer(Enseignant enseignant);
	List<Etudiant> etudiants();

}
