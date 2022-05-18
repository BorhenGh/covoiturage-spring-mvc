package com.projet.pfe;



import java.util.List;
import java.util.Locale;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;






import com.projet.pfe.entities.Conducteur;
import com.projet.pfe.entities.Trajet;
import com.projet.pfe.metier.IConducteurmetier;
import com.projet.pfe.metier.ITrajetmetier;
@Controller
public class ConducteurController {
	
	
	
	@Autowired
public IConducteurmetier conmetier;
	@Autowired
	public ITrajetmetier trmetier;
	
	@RequestMapping(value = "/loginC")
	public String loginC(Locale locale, Model model) {
		
		return "loginC";
	}
	


	@RequestMapping(value = "/SeConnecterC")
	public String SeConnecterC(@ModelAttribute Conducteur conduc ,HttpSession session, Locale locale, Model model) {
	Conducteur conduc2 = 	conmetier.getConducteurByloginAndPassword(conduc.getLogin(),conduc.getPassword());
	
   if (conduc2 != null ) {
		
		
		session.setAttribute("conducConnecter", conduc2);
		
		
		return "AccueilC";

		
	}
	else {
		return "loginC";
	
	}
	}
	

	@RequestMapping(value = "/sedeconnecterC")
	public String sedeconnecterC(Locale locale,HttpSession session , Model model) {
		
		session.setAttribute("conducConnecter", null);
		
	return "loginC";
}



	@RequestMapping(value = "/AccueilC")
	public String AccueilC(Locale locale,HttpSession session , Model model) {
		
		
	return "AccueilC";
}
	@RequestMapping(value = "/Gtrajet")
	public String Gtrajet( Locale locale,HttpSession session , Model model) {	
Conducteur  conduc2  = (Conducteur) session.getAttribute("conducConnecter");
		
		if (conduc2 != null )
		{
		
			
			 List<Trajet>   listTr =  trmetier.getAllTrajet();
			
			 model.addAttribute("listT", listTr);
			
	return "Gtrajet";
		}
	else {
		return "loginC";
	}
	}
	
	@RequestMapping(value = "/supprimerTr")
	public String supprimerTr ( @RequestParam("id") int id3  ,  Locale locale,HttpSession session , Model model) {	
	Conducteur conduc2  = (Conducteur) session.getAttribute("conducConnecter");
		
		if (conduc2 != null )
		{
		
		trmetier.deleteTrajet(id3);
			
			
			 List<Trajet>   listTr =  trmetier.getAllTrajet();
			 model.addAttribute("listT", listTr);
			
	return "Gtrajet";
		}
	else {
		return "loginC";
	}
	}
	
	@RequestMapping(value = "/ajouterTr")
	public String ajoutertr (  Locale locale,HttpSession session , Model model) {	
	Conducteur conduc2  = (Conducteur) session.getAttribute("conducConnecter");
		
		if (conduc2 != null )
		{
	
			
	return "ajoutertr";
		}
	else {
		return "loginC";
	}
	}	
	@RequestMapping(value = "/insertT")
	public String ins ( @ModelAttribute Trajet t  ,  Locale locale,HttpSession session , Model model) {	
	Conducteur conduc2  = (Conducteur) session.getAttribute("conducConnecter");
		
		if (conduc2 != null )
		{
	
		trmetier.insertTrajet(t);
			
			
			 List<Trajet>   listTr =  trmetier.getAllTrajet();
			 model.addAttribute("listT", listTr);
			
	return "Gtrajet";
		}
	else {
		return "loginC";
	}
	}
	@RequestMapping(value = "/updatetr")
	public String updateadmin ( @ModelAttribute Conducteur adm ,  Locale locale,HttpSession session , Model model) {
	Conducteur  conduc2 = (Conducteur) session.getAttribute("conducConnecter");
		
		if (conduc2 != null )
		{
			
			
		Trajet ad2 =trmetier.getTrajetById(conduc2.getId());
			
			trmetier.updateTrajet(ad2);
			
			
			
			session.setAttribute("conducConnecter", ad2);
			
			
	return "modifiertr";
		}
	else {
		return "loginC";
	}
	}
	
	@RequestMapping(value = "/modifiertr")
	public String modifiertr(Locale locale,HttpSession session , Model model) {	
		Conducteur conduc2  = (Conducteur) session.getAttribute("conducConnecter");
		
		if (conduc2 != null )
		{
		
	return "modifiertr";
		}
	else {
		return "loginC";
	}
	}
	@RequestMapping(value = "/Gmessage")
	public String Gmessage( Locale locale,HttpSession session , Model model) {	
Conducteur  conduc2  = (Conducteur) session.getAttribute("conducConnecter");
		
		if (conduc2 != null )
		{
		
			
			 List<Trajet>   listTr =  trmetier.getAllTrajet();
			
			 model.addAttribute("listT", listTr);
			
	return "Gmessage";
		}
	else {
		return "loginC";
	}
	}
	@RequestMapping(value = "/Gdemande")
	public String Gdemande( Locale locale,HttpSession session , Model model) {	
Conducteur  conduc2  = (Conducteur) session.getAttribute("conducConnecter");
		
		if (conduc2 != null )
		{
		
			
			 List<Trajet>   listTr =  trmetier.getAllTrajet();
			
			 model.addAttribute("listT", listTr);
			
	return "Gdemande";
		}
	else {
		return "loginC";
	}
	}

	@RequestMapping(value = "/Sinscrire")
	public String Sinscrire  (Locale locale,HttpSession session , Model model) {
		return "Sinscrire";
	}
}
	
	
	



