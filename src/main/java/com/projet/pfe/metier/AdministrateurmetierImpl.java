package com.projet.pfe.metier;

import org.springframework.transaction.annotation.Transactional;

import com.projet.pfe.DAO.IAdministrateurDAO;
import com.projet.pfe.entities.Administrateur;

@Transactional
public class AdministrateurmetierImpl  implements IAdministrateurmetier {

	
	IAdministrateurDAO adminDAO ;
	
	
	
	
	public void setAdminDAO(IAdministrateurDAO adminDAO) {
		this.adminDAO = adminDAO;
	}

	@Override
	public Administrateur getAdminById(int idAdmin) {
		// TODO Auto-generated method stub
		return adminDAO.getAdminById(idAdmin);
	}

	@Override
	public Administrateur getAdminByloginAndPassword(String login,
			String passWord) {
	
		return adminDAO.getAdminByloginAndPassword(login, passWord);
	}

	@Override
	public void insertAdmin(Administrateur user) {
		adminDAO.insertAdmin(user);		
	}

	@Override
	public void updateAdmin(Administrateur user) {
		adminDAO.updateAdmin(user);
		
	}

}
