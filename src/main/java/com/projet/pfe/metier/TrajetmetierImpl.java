package com.projet.pfe.metier;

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
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Trajet> getAllTrajetByVoyageur(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Trajet> getAllTrajet() {
		// TODO Auto-generated method stub
		return teDAO.getAllTrajet();
	}

}
