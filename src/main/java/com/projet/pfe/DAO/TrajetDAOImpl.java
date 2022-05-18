package com.projet.pfe.DAO;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import com.projet.pfe.entities.Trajet;

public class TrajetDAOImpl implements ITrajetDAO {
	@PersistenceContext
	private EntityManager em;
	

	@Override
	public Trajet getTrajetById(int idTrajet) {
Trajet t = em.find(Trajet.class,idTrajet);
		return t;
	}

	@Override
	public void insertTrajet(Trajet t) {
em.persist(t);
		
	}

	public void updateTrajet(Trajet t) {
em.merge(t);
		
	}

	@Override
	public void deleteTrajet(int idTrajet) {
em.remove(em.find(Trajet.class,idTrajet));
		
	}

	@Override
	public List<Trajet> getAllTrajetByConducteur(int id) {
		String sql =" Select c From Conducteur c ";
		

		Query req = em.createQuery(sql);
      return  req.getResultList();
		
	}

	@Override
	public List<Trajet> getAllTrajetByVoyageur(int id) {
		String sql =" Select v From Voyageur v ";
		

		Query req = em.createQuery(sql);
      return  req.getResultList();
		
	}

	@Override
	public List<Trajet> getAllTrajet() {
	String sql =" Select v From Trajet v ";
		

		Query req = em.createQuery(sql);
      return  req.getResultList();
		
		
	}



}
