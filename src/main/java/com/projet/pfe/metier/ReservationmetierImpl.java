package com.projet.pfe.metier;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import com.projet.pfe.DAO.IReservationDAO;
import com.projet.pfe.DAO.ITrajetDAO;
import com.projet.pfe.entities.Reservation;
import com.projet.pfe.entities.Trajet;

@Transactional
public class ReservationmetierImpl implements IReservationmetier {
IReservationDAO reDAO;
ITrajetDAO teDAO;

	public void setTeDAO(ITrajetDAO teDAO) {
		this.teDAO = teDAO;
	}
	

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
	public void updateReservation(Reservation r) {
		reDAO.updateReservation(r);
	}

	@Override
	public List<Reservation> getAllReservation() {
		return reDAO.getAllReservation();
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

	@Override
	public void reserverPlace(Reservation r) {
		Trajet t = teDAO.getTrajetById(r.getTrajet().getId());
		t.setNb_places(t.getNb_places() - 1);
		r.setTrajet(t);
		r.setEtat("en attente");
		reDAO.insertReservation(r);
	}

	@Override
	public void annulerReservation(int idReservation) {
		Reservation r = reDAO.getReservationById(idReservation);
		if (r == null) {
			return;
		}
		if (!"refusee".equals(r.getEtat())) {
			Trajet t = r.getTrajet();
			t.setNb_places(t.getNb_places() + 1);
		}
		reDAO.deleteReservation(idReservation);
	}

	@Override
	public void accepterReservation(int idReservation) {
		Reservation r = reDAO.getReservationById(idReservation);
		if (r != null && "en attente".equals(r.getEtat())) {
			r.setEtat("acceptee");
		}
	}

	@Override
	public void refuserReservation(int idReservation) {
		Reservation r = reDAO.getReservationById(idReservation);
		if (r != null && !"refusee".equals(r.getEtat())) {
			r.setEtat("refusee");
			Trajet t = r.getTrajet();
			t.setNb_places(t.getNb_places() + 1);
		}
	}

}
