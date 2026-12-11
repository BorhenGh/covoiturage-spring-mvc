package com.projet.pfe.DAO;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import com.projet.pfe.entities.Reservation;

public class ReservationDAOImpl implements IReservationDAO {

	@PersistenceContext
	private EntityManager em;


	@Override
	public Reservation getReservationById(int idReservation) {
	Reservation r = em.find(Reservation.class, idReservation);
		return r;
	}

	@Override
	public void insertReservation(Reservation r) {
	em.persist(r);

	}

	@Override
	public void updateReservation(Reservation r) {
		em.merge(r);
	}

	@Override
	public void deleteReservation(int idReservation) {
		Reservation r = em.find(Reservation.class, idReservation);
		if (r != null) {
			em.remove(r);
		}
	}

	@Override
	public List<Reservation> getAllReservation() {
		Query req = em.createQuery(" Select r From Reservation r ORDER BY r.date_reserv DESC");
		return req.getResultList();
	}

	@Override
	public List<Reservation> getAllReservationByConducteur(int id) {
		String sql =" Select r From Reservation r WHERE r.trajet.conducteur.id = :id ORDER BY r.date_reserv DESC";


		Query req = em.createQuery(sql);
		req.setParameter("id", id);
      return  req.getResultList();

	}

	@Override
	public List<Reservation> getAllReservationByVoyageur(int id) {
		String sql =" Select v From Reservation v WHERE v.voyageur.id = :id ORDER BY v.date_reserv DESC";


		Query req = em.createQuery(sql);
		req.setParameter("id", id);
      return  req.getResultList();

	}

}
