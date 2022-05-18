package com.projet.pfe.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity 
public class Voiture {
	@Id
	@Column(name="idVoiture")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	@Column
	private String marque;
	@Column
	private String model;
	@Column
	private int nb_place;
	@Column
	private int nb_place_dispo;
	

	public Voiture(String marque, String model, int nb_place, int nb_place_dispo) {
		super();
		this.marque = marque;
		this.model = model;
		this.nb_place = nb_place;
		this.nb_place_dispo = nb_place_dispo;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getMarque() {
		return marque;
	}


	public void setMarque(String marque) {
		this.marque = marque;
	}


	public String getModel() {
		return model;
	}


	public void setModel(String model) {
		this.model = model;
	}


	public int getNb_place() {
		return nb_place;
	}


	public void setNb_place(int nb_place) {
		this.nb_place = nb_place;
	}


	public int getNb_place_dispo() {
		return nb_place_dispo;
	}


	public void setNb_place_dispo(int nb_place_dispo) {
		this.nb_place_dispo = nb_place_dispo;
	}


	public Voiture() {
		
	}

}
