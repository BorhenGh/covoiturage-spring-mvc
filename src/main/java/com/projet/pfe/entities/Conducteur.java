package com.projet.pfe.entities;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import javax.persistence.PrimaryKeyJoinColumn;


@Entity
@PrimaryKeyJoinColumn(name="idUser")
public class Conducteur extends User  {

	// supprimer un conducteur supprime ses trajets (et leurs réservations)
	@OneToMany(mappedBy="conducteur", cascade=CascadeType.REMOVE)
	private List<Trajet> trajets;

	public Conducteur(String nom, String prenom, int cin, int age,
			String ville, int code_p, String adresse, String mail,
			String login, String etat,String password) {
		super(nom, prenom, cin, age, ville, code_p, adresse, mail, login, password, etat);
		// TODO Auto-generated constructor stub
	}

	public Conducteur() {

	}

	public List<Trajet> getTrajets() {
		return trajets;
	}

}
