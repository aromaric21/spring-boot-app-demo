package com.anr.gcs.entities;

import java.util.Collection;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "cours")
public class Cours {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String intitule;
	private String remarque;
	private Date debut;
	private int duree;
	@OneToMany(mappedBy = "cours")
	private Collection<Participation> participations;
	@ManyToOne //Plusieurs cours sont dispanser par un et un seul enseignant
	private Enseignant enseignant;
	
	
	
	public Collection<Participation> getParticipations() {
		return participations;
	}
	public void setParticipations(Collection<Participation> participations) {
		this.participations = participations;
	}
	public long getId() {
		return id;
	}
	public void setId(long idCours) {
		this.id = idCours;
	}
	public String getIntitule() {
		return intitule;
	}
	public void setIntitule(String intitule) {
		this.intitule = intitule;
	}
	public String getRemarque() {
		return remarque;
	}
	public void setRemarque(String remarque) {
		this.remarque = remarque;
	}
	public Date getDebut() {
		return debut;
	}
	public void setDebut(Date debut) {
		this.debut = debut;
	}
	public int getDuree() {
		return duree;
	}
	public void setDuree(int duree) {
		this.duree = duree;
	}
	public Enseignant getEnseignant() {
		return enseignant;
	}
	public void setEnseignant(Enseignant enseignant) {
		this.enseignant = enseignant;
	}
	
	
}
