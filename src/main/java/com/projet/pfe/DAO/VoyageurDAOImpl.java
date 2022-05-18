package com.projet.pfe.DAO;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import com.projet.pfe.entities.Conducteur;
import com.projet.pfe.entities.Voyageur;

public class VoyageurDAOImpl implements IVoyageurDAO {
	@PersistenceContext
	private EntityManager em;

	@Override
	public Voyageur getVoyageurById(int idVoyageur) {
Voyageur vo = em.find(Voyageur.class,idVoyageur);
		return vo;
	}

	@Override
	public Voyageur getVoyageurByloginAndPassword(String login, String passWord) {
	
		Voyageur v = null ;
		
		String sql =" Select v From Voyageur v WHERE   v.login=:x  AND v.password=:y";
		
		Query req = em.createQuery(sql);
      req.setParameter("x", login);
      req.setParameter("y", passWord);
      if (!req.getResultList().isEmpty()) {
  		
      	v=  (Voyageur) req.getSingleResult();
      	  
  	}
        
        return v ;
	}

	@Override
	public void insertVoyageur(Voyageur Voyageur) {
	em.persist(Voyageur);
		
	}

	@Override
	public void updateVoyageur(Voyageur Voyageur) {
	em.merge(Voyageur);
		
	}

	@Override
	public void deleteVoyageur(int idVoyageur) {
	em.remove(em.find(Voyageur.class,idVoyageur));
		
	}

	@Override
	public List<Voyageur> getAllVoyageur() {
		String sql =" Select v From Voyageur v ";
			

		Query req = em.createQuery(sql);
      return  req.getResultList();
	}

}
