package com.projet.pfe.metier;

import java.util.List;

import com.projet.pfe.entities.Avis;

public interface IAvismetier {

	public Avis getAvisById(int idAvis);
	public void insertAvis(Avis a);
	public void updateAvis(Avis a);
	public void deleteAvis(int idAvis);
	public List<Avis> getAllAvis();
	
}
