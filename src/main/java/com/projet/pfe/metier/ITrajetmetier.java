package com.projet.pfe.metier;

import java.util.Date;
import java.util.List;

import com.projet.pfe.entities.Trajet;

public interface ITrajetmetier {
	public Trajet getTrajetById(int idTrajet);
	public void insertTrajet(Trajet t);
	public void updateTrajet(Trajet t);
	public void deleteTrajet(int idTrajet);
	public List<Trajet> getAllTrajetByConducteur(int id);
	public List<Trajet> getAllTrajetByVoyageur(int id);
	public List<Trajet> getAllTrajet();
	public List<Trajet> rechercherTrajets(String depart, String arrivee, Date date);
	

}
