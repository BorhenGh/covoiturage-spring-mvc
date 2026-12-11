package com.projet.pfe.metier;

import java.util.Date;
import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import com.projet.pfe.DAO.ITrajetDAO;
import com.projet.pfe.entities.Trajet;

@Transactional
public class TrajetmetierImpl implements ITrajetmetier {
ITrajetDAO teDAO;


	
	public void setTeDAO(ITrajetDAO teDAO) {
	this.teDAO = teDAO;
}

	public Trajet getTrajetById(int idTrajet) {
		
		return teDAO.getTrajetById(idTrajet);
	}

	@Override
	public void insertTrajet(Trajet t) {
	teDAO.insertTrajet(t);
		
	}

	@Override
	public void updateTrajet(Trajet t) {
		teDAO.updateTrajet(t);
		
	}

	@Override
	public void deleteTrajet(int idTrajet) {
		teDAO.deleteTrajet(idTrajet);
		
	}

	@Override
	public List<Trajet> getAllTrajetByConducteur(int id) {
		return teDAO.getAllTrajetByConducteur(id);
	}

	@Override
	public List<Trajet> getAllTrajetByVoyageur(int id) {
		return teDAO.getAllTrajetByVoyageur(id);
	}

	@Override
	public List<Trajet> getAllTrajet() {
		// TODO Auto-generated method stub
		return teDAO.getAllTrajet();
	}

	@Override
	public List<Trajet> rechercherTrajets(String depart, String arrivee, Date date) {
		return teDAO.rechercherTrajets(depart, arrivee, date);
	}

}
