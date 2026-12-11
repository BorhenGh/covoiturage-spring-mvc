package com.projet.pfe.metier;

import java.util.List;

import com.projet.pfe.entities.Reservation;

public interface IReservationmetier {
	public Reservation getReservationById(int idReservation);
	public void insertReservation(Reservation r);
	public void updateReservation(Reservation r);
	public void deleteReservation(int idReservation);
	public List<Reservation> getAllReservation();
	public List<Reservation> getAllReservationByConducteur(int id);
	public List<Reservation> getAllReservationByVoyageur(int id);

	// réserver une place : la réservation est "en attente" et le trajet perd une place
	public void reserverPlace(Reservation r);
	// annulation par le voyageur : la place est rendue (sauf si la demande était refusée)
	public void annulerReservation(int idReservation);
	// réponses du conducteur
	public void accepterReservation(int idReservation);
	public void refuserReservation(int idReservation);

}
