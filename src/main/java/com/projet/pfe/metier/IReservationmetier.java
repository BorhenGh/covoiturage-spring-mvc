package com.projet.pfe.metier;

import java.util.List;

import com.projet.pfe.entities.Reservation;

public interface IReservationmetier {
	public Reservation getReservationById(int idReservation);
	public void insertReservation(Reservation r);
	public void deleteReservation(int idReservation);
	public List<Reservation> getAllReservationByConducteur(int id);
	public List<Reservation> getAllReservationByVoyageur(int id);

}
