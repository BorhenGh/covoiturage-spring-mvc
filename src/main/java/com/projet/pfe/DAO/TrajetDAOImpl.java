package com.projet.pfe.DAO;

import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TemporalType;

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
		Trajet t = em.find(Trajet.class, idTrajet);
		if (t != null) {
			em.remove(t);
		}
	}

	@Override
	public List<Trajet> getAllTrajetByConducteur(int id) {
		String sql =" Select t From Trajet t WHERE t.conducteur.id = :id ORDER BY t.date_depart DESC";


		Query req = em.createQuery(sql);
		req.setParameter("id", id);
      return  req.getResultList();

	}

	@Override
	public List<Trajet> getAllTrajetByVoyageur(int id) {
		String sql =" Select r.trajet From Reservation r WHERE r.voyageur.id = :id";


		Query req = em.createQuery(sql);
		req.setParameter("id", id);
      return  req.getResultList();

	}

	@Override
	public List<Trajet> getAllTrajet() {
	String sql =" Select v From Trajet v ORDER BY v.date_depart DESC";


		Query req = em.createQuery(sql);
      return  req.getResultList();


	}

	@Override
	public List<Trajet> rechercherTrajets(String depart, String arrivee, Date date) {
		StringBuilder sql = new StringBuilder(
				" Select t From Trajet t WHERE t.etat = 'accepter' AND t.conducteur.etat = 'valider'"
						+ " AND t.nb_places > 0 AND t.date_depart >= :aujourdhui");
		boolean filtreDepart = depart != null && depart.trim().length() > 0;
		boolean filtreArrivee = arrivee != null && arrivee.trim().length() > 0;
		if (filtreDepart) {
			sql.append(" AND lower(t.lieu_depart) LIKE :depart");
		}
		if (filtreArrivee) {
			sql.append(" AND lower(t.lieu_arrivee) LIKE :arrivee");
		}
		if (date != null) {
			sql.append(" AND t.date_depart = :jour");
		}
		sql.append(" ORDER BY t.date_depart");

		Query req = em.createQuery(sql.toString());
		req.setParameter("aujourdhui", new Date(), TemporalType.DATE);
		if (filtreDepart) {
			req.setParameter("depart", "%" + depart.trim().toLowerCase() + "%");
		}
		if (filtreArrivee) {
			req.setParameter("arrivee", "%" + arrivee.trim().toLowerCase() + "%");
		}
		if (date != null) {
			req.setParameter("jour", date, TemporalType.DATE);
		}
		return req.getResultList();
	}



}
