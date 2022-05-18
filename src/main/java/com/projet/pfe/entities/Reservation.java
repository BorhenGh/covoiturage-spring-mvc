package com.projet.pfe.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Reservation {
	@Id
	@Column(name="idRese")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	@Column
	private Date date_reserv;
	@Column
	private String contenu_reserv;
	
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

	public Reservation() {

	}

}
