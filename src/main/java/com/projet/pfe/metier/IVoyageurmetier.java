package com.projet.pfe.metier;

import java.util.List;

import com.projet.pfe.entities.Voyageur;

public interface IVoyageurmetier {
	public Voyageur getVoyageurById(int idVoyageur);
	public Voyageur getVoyageurByloginAndPassword(String login,String passWord);
	public Voyageur getVoyageurByLogin(String login);
	public void insertVoyageur(Voyageur Voyageur);
	public void updateVoyageur(Voyageur Voyageur);
	public void deleteVoyageur(int idVoyageur);
	public List<Voyageur> getAllVoyageur();

}
