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
