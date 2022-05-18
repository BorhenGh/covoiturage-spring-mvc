package com.projet.pfe.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
@Entity
public class Avis {
	@Id
	@Column(name="idAvis")
	@GeneratedValue(strategy = GenerationType.AUTO)
private int id;
	@Column
private String commentaire;
	@Column
private Date date;

	public Avis(String commentaire, Date date) {
	super();
	this.commentaire = commentaire;
	this.date = date;
}

	public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}

public String getCommentaire() {
	return commentaire;
}

public void setCommentaire(String commentaire) {
	this.commentaire = commentaire;
}

public Date getDate() {
	return date;
}

public void setDate(Date date) {
	this.date = date;
}

	public Avis() {
	
	}

}
