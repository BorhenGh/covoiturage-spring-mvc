package com.projet.pfe.metier;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import com.projet.pfe.DAO.IVoitureDAO;
import com.projet.pfe.entities.Voiture;
@Transactional
public class VoituremetierImpl implements IVoituremetier {
IVoitureDAO voDAO;
	

	public void setVoDAO(IVoitureDAO voDAO) {
	this.voDAO = voDAO;
}

	@Override
	public Voiture getVoitureById(int idVoiture) {
		// TODO Auto-generated method stub
		return voDAO.getVoitureById(idVoiture);
	}

	@Override
	public void insertVoiture(Voiture v) {
		voDAO.insertVoiture(v);
		
	}

	@Override
	public void deleteVoiture(int idVoiture) {
		voDAO.deleteVoiture(idVoiture);
		
	}

	@Override
	public List<Voiture> getAllVoitureByConducteur(int id) {
		// TODO Auto-generated method stub
		return null;
	}

}
