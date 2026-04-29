package com.anr.gcs.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.anr.gcs.dao.EnseignantDAO;
import com.anr.gcs.entities.Enseignant;

@Controller
public class HomeController {

	@Autowired
	EnseignantDAO enseignantDAO;
	
	//http://localhost:8080/
	@GetMapping("/")
	private String home() {
		return "index";
	}
	
	@GetMapping("/cours/{nom}")
	private String cours(@PathVariable(value="nom") String intitule, Model model) {
		System.out.println("Paramètre recupéré:" +intitule);
		model.addAttribute("intitule", intitule);
		return "cours";
	}
	
	@GetMapping("/enseignants")
	private String enseignant(Model model) {
		List<Enseignant> enseignants = enseignantDAO.findAll();
		model.addAttribute("enseignants", enseignants);
		return "enseignants/index";
	}
	
	@GetMapping("/infos/{id}")
	private String infos(@PathVariable(value= "id") long idEnseignant, Model model) {
		Enseignant  enseignant = enseignantDAO.findById(idEnseignant)
				.orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
		model.addAttribute("enseignant", enseignant);
		return "infos";
	}
	
	@GetMapping("/etudiants")
	private String etudiant() {
		return "etudiant";
	}
}
