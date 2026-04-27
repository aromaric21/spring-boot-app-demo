package com.anr.gcs.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class HomeController {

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
	private String enseignant() {
		return "enseignant";
	}
	
	@GetMapping("/etudiants")
	private String etudiant() {
		return "etudiant";
	}
}
