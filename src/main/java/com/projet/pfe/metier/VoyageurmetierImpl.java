package com.projet.pfe.metier;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import com.projet.pfe.DAO.IVoyageurDAO;
import com.projet.pfe.entities.Voyageur;


@Transactional
public class VoyageurmetierImpl implements IVoyageurmetier {
IVoyageurDAO vouDAO;
	

	public void setVouDAO(IVoyageurDAO vouDAO) {
	this.vouDAO = vouDAO;
}

	@Override
	public Voyageur getVoyageurById(int idVoyageur) {
		// TODO Auto-generated method stub
		return vouDAO.getVoyageurById(idVoyageur);
	}

	@Override
	public Voyageur getVoyageurByloginAndPassword(String login, String passWord) {
		// TODO Auto-generated method stub
		return vouDAO.getVoyageurByloginAndPassword(login, passWord);
	}

	@Override
	public Voyageur getVoyageurByLogin(String login) {
		return vouDAO.getVoyageurByLogin(login);
	}

	@Override
	public void insertVoyageur(Voyageur Voyageur) {
		vouDAO.insertVoyageur(Voyageur);
		
	}

	@Override
	public void updateVoyageur(Voyageur Voyageur) {
		vouDAO.updateVoyageur(Voyageur);
		
	}

	@Override
	public void deleteVoyageur(int idVoyageur) {
		vouDAO.deleteVoyageur(idVoyageur);
		
	}

	@Override
	public List<Voyageur> getAllVoyageur() {
		// TODO Auto-generated method stub
		return vouDAO.getAllVoyageur();
	}

}
