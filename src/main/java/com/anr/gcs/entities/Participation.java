package com.anr.gcs.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="participations")
public class Participation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long idParticipation;
	@ManyToOne
	private Cours cours;
	@ManyToOne
	private Etudiant etudiant;
	private double note;
	private String observation;
	private boolean present;
		
	
	
	public Participation() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Participation(Etudiant etudiant, Cours cours, boolean present, double note) {
		super();
		this.cours = cours;
		this.etudiant = etudiant;
		this.note = note;
		this.present = present;
	}



	public long getIdParticipation() {
		return idParticipation;
	}
	public void setIdParticipation(long idParticipation) {
		this.idParticipation = idParticipation;
	}
	public Cours getCours() {
		return cours;
	}
	public void setCours(Cours cours) {
		this.cours = cours;
	}
	public Etudiant getEtudiant() {
		return etudiant;
	}
	public void setEtudiant(Etudiant etudiant) {
		this.etudiant = etudiant;
	}
	public double getNote() {
		return note;
	}
	public void setNote(double note) {
		this.note = note;
	}
	public String getObservation() {
		return observation;
	}
	public void setObservation(String observation) {
		this.observation = observation;
	}
	public boolean isPresent() {
		return present;
	}
	public void setPresent(boolean present) {
		this.present = present;
	}
		
}

