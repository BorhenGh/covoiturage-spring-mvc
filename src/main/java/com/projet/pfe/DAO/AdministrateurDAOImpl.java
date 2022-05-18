package com.projet.pfe.DAO;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import com.projet.pfe.entities.Administrateur;
import com.projet.pfe.entities.Conducteur;

public class AdministrateurDAOImpl implements IAdministrateurDAO {
	
	
	@PersistenceContext
	private EntityManager em;
	
	

	
	
	@Override
	public Administrateur getAdminById(int idAdmin) {
Administrateur admin =    em.find(Administrateur.class, idAdmin);
		
		return admin;
	}

	@Override
	public Administrateur getAdminByloginAndPassword(String login,
			String passWord) {
		
		Administrateur admin = null ;
		
		String sql =" Select u From Administrateur u WHERE   u.login=:x  AND u.password=:y";
		
		Query req = em.createQuery(sql);
      req.setParameter("x", login);
      req.setParameter("y", passWord);
		
      
      if (!req.getResultList().isEmpty()) {
		
    	admin=  (Administrateur) req.getSingleResult();
    	  
	}
		return  admin;
      
	}
	
	

	@Override
	public void insertAdmin(Administrateur user) {
em.persist(user);		
	}

	@Override
	public void updateAdmin(Administrateur user) {
em.merge(user);
		
	


	}
}