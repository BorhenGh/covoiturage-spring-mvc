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
	public void deleteReservation(int idReservation) {
	em.remove( em.find(Reservation.class, idReservation));
		
	}

	@Override
	public List<Reservation> getAllReservationByConducteur(int id) {
		String sql =" Select r From Reservation r ";
		

		Query req = em.createQuery(sql);
      return  req.getResultList();
		
	}

	@Override
	public List<Reservation> getAllReservationByVoyageur(int id) {
		String sql =" Select v From Reservation v ";
		

		Query req = em.createQuery(sql);
      return  req.getResultList();
		
	}

}
