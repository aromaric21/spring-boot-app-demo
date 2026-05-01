package com.anr.gcs.errors;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
public class GererErreurs {
	
	@ExceptionHandler(Exception.class)
	public  ModelAndView handleError(Exception ex) {
		
		ModelAndView mav=new ModelAndView("errors/generic");
		mav.addObject("title", "Erreur inattendue");
		mav.addObject("message", "Une erreur est survenue dans votre application!!!");
		mav.addObject("message", ex.getMessage());
		return mav;
	}

}
