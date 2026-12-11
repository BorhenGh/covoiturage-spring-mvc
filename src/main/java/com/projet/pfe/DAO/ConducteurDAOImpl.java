package com.projet.pfe.DAO;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import com.projet.pfe.entities.Conducteur;

public class ConducteurDAOImpl implements IConducteurDAO {
	@PersistenceContext
	private EntityManager em;
	
	

	@Override
	public Conducteur getConducteurById(int idConducteur) {
	Conducteur con = em.find(Conducteur.class,idConducteur);
		return con;
	}

	@Override
	public Conducteur getConducteurByloginAndPassword(String login,
			String passWord) {
		Conducteur c = null ; 
		
	String sql =" Select c From Conducteur c WHERE   c.login=:x  AND c.password=:y";
		Query req = em.createQuery(sql);
      req.setParameter("x", login);
      req.setParameter("y", passWord);
       
      if (!req.getResultList().isEmpty()) {
		
    	c=  (Conducteur) req.getSingleResult();
    	  
	}
      
      
      return c ;
      
	
	}

	@Override
	public Conducteur getConducteurByLogin(String login) {
		Query req = em.createQuery(" Select c From Conducteur c WHERE c.login = :x");
		req.setParameter("x", login);
		List<?> liste = req.getResultList();
		return liste.isEmpty() ? null : (Conducteur) liste.get(0);
	}

	@Override
	public void insertConducteur(Conducteur conducteur) {
	em.persist(conducteur);
		
	}

	@Override
	public void updateConducteur(Conducteur conducteur) {
	em.merge(conducteur);
		
	}

	@Override
	public void deleteConducteur(int idConducteur) {
		// ses trajets et leurs réservations sont supprimés en cascade
		Conducteur c = em.find(Conducteur.class, idConducteur);
		if (c != null) {
			em.remove(c);
		}
		
	}

	@Override
	public List<Conducteur> getAllConducteur() {
		String sql =" Select c From Conducteur c ORDER BY c.id DESC";
		

		Query req = em.createQuery(sql);
      return  req.getResultList();
		
	}

}
