package com.projet.pfe.DAO;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import com.projet.pfe.entities.Avis;

public class AvisDAOImpl implements IAvisDAO  {
	@PersistenceContext
	private EntityManager em;
	
	

	@Override
	public Avis getAvisById(int idAvis) {
	Avis avis = em.find(Avis.class,idAvis);
		return avis;
	}

	@Override
	public void insertAvis(Avis a) {
	em.persist(a);
		
	}

	@Override
	public void updateAvis(Avis a) {
	em.merge(a);
		
	}

	@Override
	public void deleteAvis(int idAvis) {
em.remove(em.find(Avis.class,idAvis));
		
	}

	@Override
	public List<Avis> getAllAvis() {
		String sql =" Select a From Avis a ";
		

		Query req = em.createQuery(sql);
      return  req.getResultList();
		
	}

}
