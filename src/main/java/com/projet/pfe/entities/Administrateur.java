package com.projet.pfe.entities;

import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
@Entity
@PrimaryKeyJoinColumn(name="idUser")
public class Administrateur extends User{
	public Administrateur(String nom, String prenom, int cin, int age,
			String ville, int code_p, String adresse, String mail,
			String login,String etat, String password) {
		super(nom, prenom, cin, age, ville, code_p, adresse, mail, login, password,etat);
		// TODO Auto-generated constructor stub
	}

	public Administrateur() {
		
	}

}
