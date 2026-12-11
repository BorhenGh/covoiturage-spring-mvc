package com.projet.pfe.DAO;

import java.util.List;

import com.projet.pfe.entities.Conducteur;

public interface IConducteurDAO {
	public Conducteur getConducteurById(int idConducteur);
	public Conducteur getConducteurByloginAndPassword(String login,String passWord);
	public Conducteur getConducteurByLogin(String login);
	public void insertConducteur(Conducteur conducteur);
	public void updateConducteur(Conducteur conducteur);
	public void deleteConducteur(int idConducteur);
	public List<Conducteur> getAllConducteur();
}
