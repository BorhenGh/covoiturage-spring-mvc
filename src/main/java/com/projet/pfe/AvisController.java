package com.projet.pfe;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.projet.pfe.metier.IAvismetier;
@Controller
public class AvisController {

	@Autowired
	public IAvismetier avisMetier; 
	
	
}
