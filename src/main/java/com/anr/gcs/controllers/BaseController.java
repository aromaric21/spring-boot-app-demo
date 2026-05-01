package com.anr.gcs.controllers;

import org.springframework.beans.factory.annotation.Autowired;

import com.anr.gcs.dao.CoursDAO;
import com.anr.gcs.dao.EnseignantDAO;
import com.anr.gcs.dao.EtudiantDAO;
import com.anr.gcs.dao.ParticipationDAO;
import com.anr.gcs.dao.PersonneDAO;

public class BaseController{
	
	@Autowired
	protected EnseignantDAO enseignantDAO;
	@Autowired
	protected ParticipationDAO participationDAO;
	@Autowired
	protected PersonneDAO personneDAO;
	@Autowired
	protected EtudiantDAO etudiantDAO;
	@Autowired
	protected CoursDAO coursDAO;

}
