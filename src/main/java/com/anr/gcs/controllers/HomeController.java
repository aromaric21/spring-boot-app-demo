package com.anr.gcs.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController extends BaseController {
	
	//http://localhost:8080/
	@GetMapping("/")
	private String home(Model model) {
		model.addAttribute("a", "active");
		model.addAttribute("title", "TABLEAU DE BOARD");
		return "index";
	}
	
}
