package com.projet.pfe;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;


import com.projet.pfe.metier.IVoituremetier;

@Controller
public class VoitureController {
	@Autowired
public	IVoituremetier vometier ; 

}
