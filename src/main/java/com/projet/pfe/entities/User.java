package com.projet.pfe.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class User {
	@Id
	@Column(name="idUser")
	@GeneratedValue(strategy = GenerationType.AUTO)
private int id;
	@Column
private String nom;
	@Column
private String prenom;
	
	@Column
private String etat;
	
	
	@Column
private int cin;
	@Column
private int age;
	@Column
private String ville;
	@Column
private int code_p;
	@Column
private String adresse;
	@Column
private String mail;
	@Column
private String login;
	@Column
private String password;
    




	public int getId() {
	return id;
}





public void setId(int id) {
	this.id = id;
}





public String getNom() {
	return nom;
}





public void setNom(String nom) {
	this.nom = nom;
}





public String getPrenom() {
	return prenom;
}





public void setPrenom(String prenom) {
	this.prenom = prenom;
}





public int getCin() {
	return cin;
}





public void setCin(int cin) {
	this.cin = cin;
}





public int getAge() {
	return age;
}





public void setAge(int age) {
	this.age = age;
}





public String getVille() {
	return ville;
}





public void setVille(String ville) {
	this.ville = ville;
}





public int getCode_p() {
	return code_p;
}





public void setCode_p(int code_p) {
	this.code_p = code_p;
}





public String getEtat() {
	return etat;
}





public void setEtat(String etat) {
	this.etat = etat;
}





public String getAdresse() {
	return adresse;
}





public void setAdresse(String adresse) {
	this.adresse = adresse;
}





public String getMail() {
	return mail;
}





public void setMail(String mail) {
	this.mail = mail;
}





public String getLogin() {
	return login;
}





public void setLogin(String login) {
	this.login = login;
}





public String getPassword() {
	return password;
}





public void setPassword(String password) {
	this.password = password;
}





	public User(String nom, String prenom, int cin, int age, String ville,
		int code_p, String adresse, String mail, String login, String password,String etat) {
	super();
	this.nom = nom;
	this.prenom = prenom;
	this.cin = cin;
	this.age = age;
	this.ville = ville;
	this.code_p = code_p;
	this.adresse = adresse;
	this.mail = mail;
	this.login = login;
	this.password = password;
	this.etat = "nouveau";
}





	public User() {
		
		
	}

}
