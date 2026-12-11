package com.projet.pfe.entities;

import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.format.annotation.DateTimeFormat;

@Entity
public class Trajet {
	@Id
	@Column(name="idTrajet")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	// format envoyé par <input type="date">
	@Column
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date date_depart;
	@Column
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date date_arrivee;
	// places encore libres (diminue à chaque réservation)
	@Column
	private int nb_places;

	// conducteur qui a publié le trajet
	@ManyToOne
	@JoinColumn(name="idConducteur")
	private Conducteur conducteur;

	// supprimer un trajet supprime aussi ses réservations
	@OneToMany(mappedBy="trajet", cascade=CascadeType.REMOVE)
	private List<Reservation> reservations;
	@Column
	private int distance;
	@Column
	private String titre;
	@Column
	private String lieu;
	@Column
	private String lieu_depart;
	@Column
	private String lieu_arrivee;
	@Column
	private String desc_trajet;
	

	@Column
	private String etat;
	
	public Date getDate_arrivee() {
		return date_arrivee;
	}


	public int getNb_places() {
		return nb_places;
	}


	public void setNb_places(int nb_places) {
		this.nb_places = nb_places;
	}


	public Conducteur getConducteur() {
		return conducteur;
	}


	public void setConducteur(Conducteur conducteur) {
		this.conducteur = conducteur;
	}


	public List<Reservation> getReservations() {
		return reservations;
	}


	public String getEtat() {
		return etat;
	}


	public void setEtat(String etat) {
		this.etat = etat;
	}


	public void setDate_arrivee(Date date_arrivee) {
		this.date_arrivee = date_arrivee;
	}


	public Trajet(Date date_depart, Date date_arrviee, int distance,
			String titre, String lieu, String lieu_depart, String lieu_arrivee,
			String desc_trajet) {
		super();
		this.date_depart = date_depart;
		this.date_arrivee = date_arrviee;
		this.distance = distance;
		this.titre = titre;
		this.lieu = lieu;
		this.lieu_depart = lieu_depart;
		this.lieu_arrivee = lieu_arrivee;
		this.desc_trajet = desc_trajet;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public Date getDate_depart() {
		return date_depart;
	}


	public void setDate_depart(Date date_depart) {
		this.date_depart = date_depart;
	}


	public Date getDate_arrviee() {
		return date_arrivee;
	}


	public void setDate_arrviee(Date date_arrviee) {
		this.date_arrivee = date_arrviee;
	}


	public int getDistance() {
		return distance;
	}


	public void setDistance(int distance) {
		this.distance = distance;
	}


	public String getTitre() {
		return titre;
	}


	public void setTitre(String titre) {
		this.titre = titre;
	}


	public String getLieu() {
		return lieu;
	}


	public void setLieu(String lieu) {
		this.lieu = lieu;
	}


	public String getLieu_depart() {
		return lieu_depart;
	}


	public void setLieu_depart(String lieu_depart) {
		this.lieu_depart = lieu_depart;
	}


	public String getLieu_arrivee() {
		return lieu_arrivee;
	}


	public void setLieu_arrivee(String lieu_arrivee) {
		this.lieu_arrivee = lieu_arrivee;
	}


	public String getDesc_trajet() {
		return desc_trajet;
	}


	public void setDesc_trajet(String desc_trajet) {
		this.desc_trajet = desc_trajet;
	}


	public Trajet() {
		// TODO Auto-generated constructor stub
	}

}
