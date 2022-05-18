package com.projet.pfe;

import java.util.Locale;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.projet.pfe.entities.Conducteur;
import com.projet.pfe.entities.Voyageur;
import com.projet.pfe.metier.IVoyageurmetier;

@Controller
public class VoyageurController {
	@Autowired
	
	public IVoyageurmetier voimetier;
	@RequestMapping(value = "/loginV")
	public String loginC(Locale locale, Model model) {
		
		return "loginV";
	}
	@RequestMapping(value = "/SeConnecterV")
	public String SeConnecterV(@ModelAttribute Voyageur voya ,HttpSession session, Locale locale, Model model) {
Voyageur voyag = voimetier.getVoyageurByloginAndPassword(voya.getLogin(),voya.getPassword());
if (voyag!=null){
	session.setAttribute("voyConnecter", voyag);
	return "AccueilV";
}
else {
	return "loginV";

}

	}

	@RequestMapping(value = "/sedeconnecterV")
	public String sedeconnecterC(Locale locale,HttpSession session , Model model) {
		
		session.setAttribute("voyConnecter", null);
		
	return "loginV";
}
	@RequestMapping(value = "/AccueilV")
	public String AccueilV(Locale locale,HttpSession session , Model model) {
		
		
	return "AccueilV";
}



}

	

