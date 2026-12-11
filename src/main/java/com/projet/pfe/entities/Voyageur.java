package com.projet.pfe.entities;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import javax.persistence.PrimaryKeyJoinColumn;

@Entity
@PrimaryKeyJoinColumn(name="idUser")
public class Voyageur extends User {

	// supprimer un voyageur supprime ses réservations
	@OneToMany(mappedBy="voyageur", cascade=CascadeType.REMOVE)
	private List<Reservation> reservations;

	public Voyageur() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Voyageur(String nom, String prenom, int cin, int age, String ville,
			int code_p, String adresse, String mail, String login,
			String password, String etat) {
		super(nom, prenom, cin, age, ville, code_p, adresse, mail, login, password,
				etat);
		// TODO Auto-generated constructor stub
	}

	public List<Reservation> getReservations() {
		return reservations;
	}

}
