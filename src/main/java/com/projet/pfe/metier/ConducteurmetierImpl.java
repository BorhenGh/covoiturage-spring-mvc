package com.projet.pfe.metier;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import com.projet.pfe.DAO.IConducteurDAO;
import com.projet.pfe.entities.Conducteur;

@Transactional
public class ConducteurmetierImpl implements IConducteurmetier {
	
	
public IConducteurDAO conDAO;
	



	public void setConDAO(IConducteurDAO conDAO) {
	this.conDAO = conDAO;
}

	@Override
	public Conducteur getConducteurById(int idConducteur) {
		return conDAO.getConducteurById(idConducteur);
	}

	@Override
	public Conducteur getConducteurByloginAndPassword(String login,
			String passWord) {
		return conDAO.getConducteurByloginAndPassword(login, passWord);
	}

	@Override
	public Conducteur getConducteurByLogin(String login) {
		return conDAO.getConducteurByLogin(login);
	}

	@Override
	public void insertConducteur(Conducteur conducteur) {
		conDAO.insertConducteur(conducteur);
		
	}

	@Override
	public void updateConducteur(Conducteur conducteur) {
		conDAO.updateConducteur(conducteur);
		
	}

	@Override
	public void deleteConducteur(int idConducteur) {
	conDAO.deleteConducteur(idConducteur);
		
	}

	@Override
	public List<Conducteur> getAllConducteur() {
		// TODO Auto-generated method stub
		return conDAO.getAllConducteur();
	}

}
