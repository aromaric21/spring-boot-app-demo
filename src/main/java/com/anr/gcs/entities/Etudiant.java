package com.anr.gcs.entities;

import java.util.Collection;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import jakarta.persistence.OneToMany;


@Entity
@DiscriminatorValue("E")
public class Etudiant extends Personne{
	
	private String matricule;
	@OneToMany(mappedBy = "etudiant")
	private Collection<Participation> participation;
	
	
	public long getId() {
		return id;
	}
	public void setId(long id) { 
		this.id = id;
	}
	public String getTelephone() {
		return telephone;
	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	
	public Collection<Participation> getParticipation() {
		return participation;
	}
	
	public void setParticipation(Collection<Participation> participation) {
		this.participation = participation;
	}
	
	public String getMatricule() {
		return matricule;
	}
	public void setMatricule(String matricule) {
		this.matricule = matricule;
	}

}
