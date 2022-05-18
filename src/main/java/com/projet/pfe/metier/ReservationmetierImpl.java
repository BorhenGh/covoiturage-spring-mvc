package com.projet.pfe.metier;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import com.projet.pfe.DAO.IReservationDAO;
import com.projet.pfe.entities.Reservation;

@Transactional
public class ReservationmetierImpl implements IReservationmetier {
IReservationDAO reDAO;
	

	public void setReDAO(IReservationDAO reDAO) {
	this.reDAO = reDAO;
}

	@Override
	public Reservation getReservationById(int idReservation) {
		
		return reDAO.getReservationById(idReservation);
	}

	@Override
	public void insertReservation(Reservation user) {
		reDAO.insertReservation(user);
		
	}

	@Override
	public void deleteReservation(int idReservation) {
	reDAO.deleteReservation(idReservation);
		
	}

	@Override
	public List<Reservation> getAllReservationByConducteur(int id) {
		// TODO Auto-generated method stub
		return reDAO.getAllReservationByConducteur(id);
	}

	@Override
	public List<Reservation> getAllReservationByVoyageur(int id) {
		
		return reDAO.getAllReservationByVoyageur(id);
	}

}
