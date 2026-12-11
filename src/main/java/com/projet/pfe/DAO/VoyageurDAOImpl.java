package com.projet.pfe.DAO;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import com.projet.pfe.entities.Reservation;
import com.projet.pfe.entities.Trajet;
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
	public Voyageur getVoyageurByLogin(String login) {
		Query req = em.createQuery(" Select v From Voyageur v WHERE v.login = :x");
		req.setParameter("x", login);
		List<?> liste = req.getResultList();
		return liste.isEmpty() ? null : (Voyageur) liste.get(0);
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
		Voyageur v = em.find(Voyageur.class, idVoyageur);
		if (v == null) {
			return;
		}
		// rendre les places réservées avant de supprimer les réservations (cascade)
		for (Reservation r : v.getReservations()) {
			if (!"refusee".equals(r.getEtat())) {
				Trajet t = r.getTrajet();
				t.setNb_places(t.getNb_places() + 1);
			}
		}
		em.remove(v);
		
	}

	@Override
	public List<Voyageur> getAllVoyageur() {
		String sql =" Select v From Voyageur v ORDER BY v.id DESC";
			

		Query req = em.createQuery(sql);
      return  req.getResultList();
	}

}
