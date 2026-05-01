package com.anr.gcs.controllers;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
import com.anr.gcs.entities.Personne;

@Controller
public class HomeController {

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
	
	//http://localhost:8080/
	@GetMapping("/")
	private String home(Model model) {
		model.addAttribute("a", "active");
		model.addAttribute("title", "TABLEAU DE BOARD");
		return "index";
	}
	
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
	
	@GetMapping({"/enseignants", "/formateurs", "/precepteurs"})
	private String enseignant(Model model, 
			@RequestParam(value = "taille", defaultValue = "1", required = false) int taille,
			@RequestParam(value="position",defaultValue = "0", required=false) int position) {
		
		model.addAttribute("f", "active");
		Pageable pageable =PageRequest.of(position, taille);
		System.out.println("position : " +position+ " La taille : "+taille);
		Page<Enseignant> page = enseignantDAO.findAll(pageable);
		List<Enseignant> enseignants=page.getContent();
		int current=page.getNumber();
		int totalPage=page.getTotalPages();
		int size=page.getSize();
		int next=current + 1;
		int prev=current - 1;
		model.addAttribute("current", current);
		model.addAttribute("size", size);
		model.addAttribute("prev", prev);
		model.addAttribute("next", next);
		model.addAttribute("totalPage", totalPage);
		model.addAttribute("enseignants", enseignants);
		model.addAttribute("title", "LISTE DES ENSEIGNANTS");
		return "enseignants/index";
	}
	
	@PostMapping("enseignants/save")
	private String enregistrerPersonne(Enseignant personne, Model model) {
		model.addAttribute("f", "active");
		Personne resultat = personneDAO.save(personne);
		
		if (resultat != null) {
			model.addAttribute("message",
					"Enseignant " + resultat.getNom() + " d'id " + resultat.getId() + " enregistré avec succès!!" );
			model.addAttribute("enseignants", enseignantDAO.findAll());
			model.addAttribute("title", "LISTE DES ENEIGNANTS");
			return "enseignants/index";
		}else {
			return "enseignants/create";
		}
	}
	
	@GetMapping("/enseignants/create")
	private String create(Model model) {
		model.addAttribute("f", "active");
		model.addAttribute("title", "AJOUTER UN ENSEIGNANT");
		return "/enseignants/create";
	}
	
	@GetMapping("/infos/{id}")
	private String infos(@PathVariable(value= "id") long idEnseignant, Model model) {
		model.addAttribute("f", "active");
		Enseignant  enseignant = enseignantDAO.findById(idEnseignant)
				.orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
		model.addAttribute("enseignant", enseignant);
		model.addAttribute("title", "INFO SUR UN ENSEIGNANT");
		return "infos";
	}
	
	@GetMapping("/etudiants")
	private String etudiant(Model model) {
		model.addAttribute("e", "active");
		List<Etudiant> etudiants = etudiantDAO.findAll();
		model.addAttribute("etudiants", etudiants);
		model.addAttribute("title", "LISTE DES ETUDIANTS");
		return "etudiants/index";
	}
}
