package com.anr.gcs.entities;

import java.util.Collection;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;


@Entity
@DiscriminatorValue("F")
public class Enseignant extends Personne{
	
	private String fonction;
	@OneToMany(mappedBy = "enseignant") // Un Enseignant peux dispanser plusieurs cours
	private Collection<Cours> cours;
	 

	public String getFonction() {
		return fonction;
	}
	public void setFonction(String fonction) {
		this.fonction = fonction;
	}
	public Collection<Cours> getCours() {
		return cours;
	}
	public void setCours(Collection<Cours> cours) {
		this.cours = cours;
	}

    
}
