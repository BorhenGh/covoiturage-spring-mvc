package com.projet.pfe;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.projet.pfe.DAO.ITrajetDAO;
import com.projet.pfe.metier.ITrajetmetier;

@Controller
public class TrajetController {
	@Autowired
	public ITrajetmetier trmetier;
}
