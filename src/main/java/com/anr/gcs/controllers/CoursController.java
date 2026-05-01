package com.anr.gcs.controllers;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.anr.gcs.dao.CoursDAO;
import com.anr.gcs.dao.EnseignantDAO;
import com.anr.gcs.dao.EtudiantDAO;
import com.anr.gcs.dao.ParticipationDAO;
import com.anr.gcs.dao.PersonneDAO;
import com.anr.gcs.entities.Cours;
import com.anr.gcs.entities.Enseignant;
import com.anr.gcs.entities.Etudiant;
import com.anr.gcs.entities.Participation;

@Controller
public class CoursController extends BaseController{
	
	@Autowired
	EnseignantDAO enseignantDAO;
	@Autowired
	ParticipationDAO participationDAO;
	@Autowired
	PersonneDAO personneDAO;
	@Autowired
	EtudiantDAO etudiantDAO;
	@Autowired
	CoursDAO coursDAO;
	
	@GetMapping("/cours")
	private String cours(Model model) {
		model.addAttribute("c", "active");
		model.addAttribute("title", "GERER LES COURS");
		model.addAttribute("listeCours", coursDAO.findAll());
		return "cours/index";
	}
	
	@GetMapping("/cours/infos/{id}")
	private String infosCours(@PathVariable(value="id") long id, Model model) {
		Cours cours = coursDAO.findById(id).get();
		List<Participation> participations=participationDAO.findAllParticipationsByCours(id);
		model.addAttribute("etudiants", etudiantDAO.findAll());
		model.addAttribute("cours", cours);
		model.addAttribute("c", "active");
		if (participations.size()<=0) {
			model.addAttribute("title", "REMPLIR LA FICHE DE PRESENCE");
			return "cours/presences";
		}else {
			model.addAttribute("participations", participations);
			model.addAttribute("title", "FICHE DE COURS " + cours.getIntitule());
			return "cours/infos";
		}
	}
	
	@PostMapping("/cours/presence/valider/{id}")
	private String validerPresence(Model model, @PathVariable("id") long id, double[] notes,
			@RequestParam("id") long[] ids, int[] presents) {
		List<Long> idEtudiants = Arrays.stream(ids).boxed().toList();
		List<Etudiant> etudiants = etudiantDAO.findAllById(idEtudiants);
		Cours cours = coursDAO.findById(id).get();
		List<Participation> participations = new ArrayList<Participation>();
		for(int i=0; i<notes.length;i++) {
			participations.add(new Participation(etudiants.get(i), cours, presents[i]==1?true:false, notes[i]));
		}
		List<Participation> saved = participationDAO.saveAll(participations);
		model.addAttribute("participation", saved);
		model.addAttribute("cours", cours);
		model.addAttribute("message", "La liste de presence enrégistrer dans le système");
		model.addAttribute("title", "FICHE DU COURS DE " + cours.getIntitule());
		model.addAttribute("c", "active");
		return "cours/infos";		
	}
	
	@GetMapping("/cours/create")
	private String createCours(Model model) {
		model.addAttribute("c", "active");
		model.addAttribute("title", "AJOUTER UN COURS");
		model.addAttribute("enseignants", enseignantDAO.findAll());
		return "cours/create";
	}
	
	@PostMapping("/cours/save")
	private String saveCours(Model model, Cours cours,
			@DateTimeFormat(pattern="yyyy-MM-dd hh:mm:ss") LocalDateTime debutString){
		Enseignant e=enseignantDAO.findById(cours.getEnseignant().getId()).get();
		cours.setEnseignant(e);
		cours.setDebut(debutString);
		Cours saved=coursDAO.save(cours);
		model.addAttribute("message", "Cours enregistré avec succès!!");
		model.addAttribute("c", "active");
		model.addAttribute("title", "GERER LES COURS");
		model.addAttribute("listeCours", coursDAO.findAll());
		return "cours/index";
	}

}
