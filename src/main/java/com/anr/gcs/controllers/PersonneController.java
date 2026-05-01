package com.anr.gcs.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.anr.gcs.dao.CoursDAO;
import com.anr.gcs.dao.EnseignantDAO;
import com.anr.gcs.dao.EtudiantDAO;
import com.anr.gcs.dao.ParticipationDAO;
import com.anr.gcs.dao.PersonneDAO;
import com.anr.gcs.entities.Enseignant;
import com.anr.gcs.entities.Etudiant;
import com.anr.gcs.entities.Personne;

@Controller
public class PersonneController extends BaseController{
	
	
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
		return "enseignants/create";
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
	
	@GetMapping("/etudiants/create")
	private String createEtudiant(Model model) {
		model.addAttribute("title", "AJOUTER UN ETUDIANT");
		return "etudiants/create";
	}
	
	@RequestMapping(value={"/etudiants", "/apprenants"}, method = {RequestMethod.GET, RequestMethod.POST})
	private String etudiant(Model model) {
		model.addAttribute("e", "active");
		List<Etudiant> etudiants = etudiantDAO.findAll();
		model.addAttribute("etudiants", etudiants);
		model.addAttribute("title", "LISTE DES ETUDIANTS");
		return "etudiants/index";
	}
	
	@PostMapping("etudiants/save")
	private String enregistrerPersonne(Etudiant personne, Model model) {
		model.addAttribute("f", "active");
		Etudiant resultat = personneDAO.save(personne);
		
		if (resultat != null) {
			model.addAttribute("message",
					"Etudiant " + resultat.getNom() + " d'id " + resultat.getId() + " enregistré avec succès!!" );
			model.addAttribute("etudiant", etudiantDAO.findAll());
			model.addAttribute("title", "LISTE DES ETUDIANTS");
			return "forward:/etudiants";
		}else {
			return "etudiants/create";
		}
	}

}
