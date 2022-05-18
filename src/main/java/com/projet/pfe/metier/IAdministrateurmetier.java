package com.projet.pfe.metier;

import com.projet.pfe.entities.Administrateur;

public interface IAdministrateurmetier {

	

	public  Administrateur getAdminById(int idAdmin);
	public Administrateur getAdminByloginAndPassword(String login,String passWord);
	public void insertAdmin(Administrateur user);
	public void updateAdmin(Administrateur user);
	
	
	
	
}
