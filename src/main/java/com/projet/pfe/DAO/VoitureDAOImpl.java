package com.projet.pfe.DAO;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.projet.pfe.entities.Voiture;

public class VoitureDAOImpl implements IVoitureDAO {
	@PersistenceContext
	private EntityManager em;
	
	@Override
	public Voiture getVoitureById(int idVoiture) {
Voiture v = em.find(Voiture.class, idVoiture);
		return v;
	}

	@Override
	public void insertVoiture(Voiture v) {
	em.persist(v);
		
	}

	@Override
	public void deleteVoiture(int idVoiture) {
	em.remove(em.find(Voiture.class, idVoiture));
		
	}

	@Override
	public List<Voiture> getAllVoitureByConducteur(int id) {
	
		return null;
	}

}
