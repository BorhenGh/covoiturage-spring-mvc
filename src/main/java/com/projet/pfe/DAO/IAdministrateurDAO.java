package com.projet.pfe.DAO;

import com.projet.pfe.entities.Administrateur;

public interface IAdministrateurDAO {


	public  Administrateur getAdminById(int idAdmin);
	public Administrateur getAdminByloginAndPassword(String login,String passWord);
	public void insertAdmin(Administrateur user);
	public void updateAdmin(Administrateur user);
	
	


}
