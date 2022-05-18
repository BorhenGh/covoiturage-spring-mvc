package com.projet.pfe.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity 
public class Message {
	@Id
	@Column(name="idMessage")
	@GeneratedValue(strategy = GenerationType.AUTO)
private int id;
	@Column
private String titre;
	@Column
private String contenu;
	@Column
private Date date_envoi;
	@Column
private Date heure_envoi;
	

	public Date getHeure_envoi() {
		return heure_envoi;
	}

	public void setHeure_envoi(Date heure_envoi) {
		this.heure_envoi = heure_envoi;
	}

	public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}

public String getTitre() {
	return titre;
}

public void setTitre(String titre) {
	this.titre = titre;
}

public String getContenu() {
	return contenu;
}

public void setContenu(String contenu) {
	this.contenu = contenu;
}

public Date getDate_envoi() {
	return date_envoi;
}

public void setDate_envoi(Date date_envoi) {
	this.date_envoi = date_envoi;
}

	public Message(String titre, String contenu, Date date_envoi) {
	super();
	this.titre = titre;
	this.contenu = contenu;
	this.date_envoi = date_envoi;
}

	public Message() {
			}

}
