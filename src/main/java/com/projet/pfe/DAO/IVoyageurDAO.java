package com.projet.pfe.DAO;

import java.util.List;

import com.projet.pfe.entities.Voyageur;

public interface IVoyageurDAO {
	public Voyageur getVoyageurById(int idVoyageur);
	public Voyageur getVoyageurByloginAndPassword(String login,String passWord);
	public Voyageur getVoyageurByLogin(String login);
	public void insertVoyageur(Voyageur Voyageur);
	public void updateVoyageur(Voyageur Voyageur);
	public void deleteVoyageur(int idVoyageur);
	public List<Voyageur> getAllVoyageur();

}
