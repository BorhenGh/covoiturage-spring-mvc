package com.projet.pfe.DAO;

import java.util.List;

import com.projet.pfe.entities.Avis;

public interface IAvisDAO {
	public Avis getAvisById(int idAvis);
	public void insertAvis(Avis a);
	public void updateAvis(Avis a);
	public void deleteAvis(int idAvis);
	public List<Avis> getAllAvis();
}
