package com.projet.pfe.DAO;

import java.util.List;

import com.projet.pfe.entities.Voiture;

public interface IVoitureDAO {
	public Voiture getVoitureById(int idVoiture);
	public void insertVoiture(Voiture v);
	public void deleteVoiture(int idVoiture);
	public List<Voiture> getAllVoitureByConducteur(int id);

}
