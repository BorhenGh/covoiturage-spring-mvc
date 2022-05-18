package com.projet.pfe.metier;

import java.util.List;

import com.projet.pfe.entities.Voiture;

public interface IVoituremetier {
	public Voiture getVoitureById(int idVoiture);
	public void insertVoiture(Voiture v);
	public void deleteVoiture(int idVoiture);
	public List<Voiture> getAllVoitureByConducteur(int id);
}
