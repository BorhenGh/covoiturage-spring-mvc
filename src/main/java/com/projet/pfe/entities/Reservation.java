package com.projet.pfe.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
public class Reservation {
	@Id
	@Column(name="idRese")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	@Column
	@Temporal(TemporalType.TIMESTAMP)
	private Date date_reserv;
	@Column
	private String contenu_reserv;
	// "en attente", "acceptee" ou "refusee" (réponse du conducteur)
	@Column
	private String etat;

	@ManyToOne
	@JoinColumn(name="idTrajet")
	private Trajet trajet;

	@ManyToOne
	@JoinColumn(name="idVoyageur")
	private Voyageur voyageur;

	public Reservation(Date date_reserv, String contenu_reserv) {
		super();
		this.date_reserv = date_reserv;
		this.contenu_reserv = contenu_reserv;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Date getDate_reserv() {
		return date_reserv;
	}

	public void setDate_reserv(Date date_reserv) {
		this.date_reserv = date_reserv;
	}

	public String getContenu_reserv() {
		return contenu_reserv;
	}

	public void setContenu_reserv(String contenu_reserv) {
		this.contenu_reserv = contenu_reserv;
	}

	public String getEtat() {
		return etat;
	}

	public void setEtat(String etat) {
		this.etat = etat;
	}

	public Trajet getTrajet() {
		return trajet;
	}

	public void setTrajet(Trajet trajet) {
		this.trajet = trajet;
	}

	public Voyageur getVoyageur() {
		return voyageur;
	}

	public void setVoyageur(Voyageur voyageur) {
		this.voyageur = voyageur;
	}

	public Reservation() {

	}

}
