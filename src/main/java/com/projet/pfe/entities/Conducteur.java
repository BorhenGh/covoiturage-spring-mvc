package com.projet.pfe.entities;

import javax.persistence.Entity;


@Entity
public class Conducteur extends User  {
	
	

	public Conducteur(String nom, String prenom, int cin, int age,
			String ville, int code_p, String adresse, String mail,
			String login, String etat,String password) {
		super(nom, prenom, cin, age, ville, code_p, adresse, mail, login,etat, password);
		// TODO Auto-generated constructor stub
	}

	public Conducteur() {
		
	}

}
