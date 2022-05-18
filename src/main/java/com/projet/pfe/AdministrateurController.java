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

import com.projet.pfe.entities.Administrateur;
import com.projet.pfe.entities.Conducteur;
import com.projet.pfe.entities.Trajet;
import com.projet.pfe.entities.Voyageur;
import com.projet.pfe.metier.IAdministrateurmetier;
import com.projet.pfe.metier.IConducteurmetier;
import com.projet.pfe.metier.IVoyageurmetier;
import com.projet.pfe.metier.ITrajetmetier;


@Controller
public class AdministrateurController {
	
	
	@Autowired
	public IAdministrateurmetier adminmetier;

	

	
	
	@Autowired
public IConducteurmetier conmetier;
	@Autowired
	public IVoyageurmetier voimetier;


	@Autowired
	public ITrajetmetier trmetier;
	@RequestMapping(value = "/login")
	public String login(Locale locale, Model model) {
		
		return "login";
	}
	
	

	@RequestMapping(value = "/SeConnecter")
	public String SeConnecter(@ModelAttribute Administrateur admin ,HttpSession session, Locale locale, Model model) {
	Administrateur admin2 = 	adminmetier.getAdminByloginAndPassword(admin.getLogin(), admin.getPassword());
	
	if (admin2 != null ) {
		
		
		session.setAttribute("adminConnecter", admin2);
		
		
		return "Accueil";

		
	}
	else {
		return "login";
	
	}
	}
	

	@RequestMapping(value = "/sedeconnecter")
	public String sedeconnecter(Locale locale,HttpSession session , Model model) {
		
		session.setAttribute("adminConnecter", null);
		
	return "login";
}

	@RequestMapping(value = "/CompteConducteur")
	public String CompteConducteur(Locale locale,HttpSession session , Model model) {	
		Administrateur  admin  = (Administrateur) session.getAttribute("adminConnecter");
		
		if (admin != null )
		{
		
			
			 List<Conducteur>   listC =  conmetier.getAllConducteur();
			
			 model.addAttribute("listC", listC);
			
	return "CompteConducteur";
		}
	else {
		return "login";
	}
	}
	
	
	@RequestMapping(value = "/annulerCond")
	public String annulerCond ( @RequestParam("id") int id2  ,  Locale locale,HttpSession session , Model model) {	
		Administrateur  admin  = (Administrateur) session.getAttribute("adminConnecter");
		
		if (admin != null )
		{
		
			conmetier.deleteConducteur(id2);
			
			
			
			
			
			 List<Conducteur>   listC =  conmetier.getAllConducteur();
			
			 model.addAttribute("listC", listC);
			
	return "CompteConducteur";
		}
	else {
		return "login";
	}
	}
	@RequestMapping(value = "/validerCond")
	public String validerconCond ( @RequestParam("id") int id2  ,  Locale locale,HttpSession session , Model model) {	
		Administrateur  admin  = (Administrateur) session.getAttribute("adminConnecter");
		
		if (admin != null )
		{
		
	Conducteur	c=conmetier.getConducteurById(id2);
	c.setEtat("valider");
			
	conmetier.updateConducteur(c);
			
			
			
			 List<Conducteur>   listC =  conmetier.getAllConducteur();
			
			 model.addAttribute("listC", listC);
			
	return "CompteConducteur";
		}
	else {
		return "login";
	}
	}
	@RequestMapping(value = "/modifierCond")
	public String modifierCond ( @RequestParam("id") int id3  ,  Locale locale,HttpSession session , Model model) {	
		Administrateur  admin  = (Administrateur) session.getAttribute("adminConnecter");
		
		if (admin != null )
		{
			 
			
			 model.addAttribute("Conducteur",conmetier.getConducteurById(id3));
			
			 session.setAttribute("idC", id3);
			 
	return "modifierCond";
		}
	else {
		return "login";
	}
	}
	
	@RequestMapping(value = "/updateCond")
	public String updateCond ( @ModelAttribute Conducteur cond ,  Locale locale,HttpSession session , Model model) {	
		Administrateur  admin  = (Administrateur) session.getAttribute("adminConnecter");
		
		if (admin != null )
		{
			 
			
			int id =   (Integer) session.getAttribute("idC");
		Conducteur	cond2 =  conmetier.getConducteurById(id);
			
		
		
		cond2.setLogin(cond.getLogin());
		
		cond2.setPassword(cond.getPassword());
		cond2.setNom(cond.getNom());
		cond2.setPrenom(cond.getPrenom());
		cond2.setMail(cond.getMail());
		cond2.setAdresse(cond.getAdresse());
		cond2.setAge(cond.getAge());
		cond2.setCin(cond.getCin());
		
			conmetier.updateConducteur(cond2);
			 List<Conducteur>   listC =  conmetier.getAllConducteur();
				
			 model.addAttribute("listC", listC);
			
	return "CompteConducteur";
		}
	else {
		return "login";
	}
	}
	@RequestMapping(value = "/CompteVoyageur")
	public String CompteVoaygeur(Locale locale,HttpSession session , Model model) {	
		Administrateur  admin  = (Administrateur) session.getAttribute("adminConnecter");
		
		if (admin != null )
		{
			

			List<Voyageur>   listV =voimetier.getAllVoyageur();
				
			 model.addAttribute("listV", listV);
	return "CompteVoyageur";
		}
	else {
		return "login";
	}
	}
	@RequestMapping(value = "/validerVoy")
	public String validerVoy ( @RequestParam("id") int id3  ,  Locale locale,HttpSession session , Model model) {	
		Administrateur  admin  = (Administrateur) session.getAttribute("adminConnecter");
		
		if (admin != null )
		{
		
	Voyageur ve=voimetier.getVoyageurById(id3);
	ve.setEtat("valider");		
	voimetier.updateVoyageur(ve);
			
			
			
			 List<Voyageur>   listV =  voimetier.getAllVoyageur();
			
			 model.addAttribute("listV", listV);
			
	return "CompteVoyageur";
		}
	else {
		return "login";
	}
	}
	
	

	
	@RequestMapping(value = "/modifierVoy")
	public String modifierVoy ( @RequestParam("id") int id3  ,  Locale locale,HttpSession session , Model model) {	
		Administrateur  admin  = (Administrateur) session.getAttribute("adminConnecter");
		
		if (admin != null )
		{
			 
			
			 model.addAttribute("voyageur",voimetier.getVoyageurById(id3));
			 session.setAttribute("idC", id3);
	return "modifierVoy";
		}
	else {
		return "login";
	}
	}
	@RequestMapping(value = "/updateVoy")
	public String updateVoy ( @ModelAttribute Conducteur voy ,  Locale locale,HttpSession session , Model model) {	
		Administrateur  admin  = (Administrateur) session.getAttribute("adminConnecter");
		
		if (admin != null )
		{
			 
			
			int id =   (Integer) session.getAttribute("idC");
		Voyageur	voy2 =  voimetier.getVoyageurById(id);
			
		
		
		voy2.setLogin(voy.getLogin());
		
		voy2.setPassword(voy.getPassword());
		voy2.setNom(voy.getNom());
		voy2.setPrenom(voy.getPrenom());
		voy2.setMail(voy.getMail());
		voy2.setAdresse(voy.getAdresse());
		voy2.setAge(voy.getAge());
		voy2.setCin(voy.getCin());
		
			voimetier.updateVoyageur(voy2);
			
			
			
			
			


			List<Voyageur>   listV =voimetier.getAllVoyageur();
				
			 model.addAttribute("listV", listV);
			
	return "CompteVoyageur";
		}
	else {
		return "login";
	}
	}
	@RequestMapping(value = "/annulerVoy")
	public String annulerVoy ( @RequestParam("id") int id3  ,  Locale locale,HttpSession session , Model model) {	
		Administrateur  admin  = (Administrateur) session.getAttribute("adminConnecter");
		
		if (admin != null )
		{
		
			voimetier.deleteVoyageur(id3);
			 List<Voyageur>   listV =  voimetier.getAllVoyageur();
			
			 model.addAttribute("listV", listV);
			
	return "CompteVoyageur";
		}
	else {
		return "login";
	}
	}
	
	@RequestMapping(value = "/trajetsPublier")
	public String trajetsPublier( Locale locale,HttpSession session , Model model) {	
		Administrateur  admin  = (Administrateur) session.getAttribute("adminConnecter");
		
		if (admin != null )
		{
		
			
			 List<Trajet>   listTr =  trmetier.getAllTrajet();
			
			 model.addAttribute("listT", listTr);
			
	return "trajetsPublier";
		}
	else {
		return "login";
	}
	}
	@RequestMapping(value = "/validerTr")
	public String validerTr ( @RequestParam("id") int id3  ,  Locale locale,HttpSession session , Model model) {	
		Administrateur  admin  = (Administrateur) session.getAttribute("adminConnecter");
		
		if (admin != null )
		{
		
	Trajet te=trmetier.getTrajetById(id3);		
	te.setEtat("accepter");
	trmetier.updateTrajet(te);
	
			
			
			
			 List<Trajet>   listTr =  trmetier.getAllTrajet();
			 model.addAttribute("listT", listTr);
			
	return "trajetsPublier";
		}
	else {
		return "login";
	}
	}
	@RequestMapping(value = "/annulerTr")
	public String annulerTr ( @RequestParam("id") int id3  ,  Locale locale,HttpSession session , Model model) {	
		Administrateur  admin  = (Administrateur) session.getAttribute("adminConnecter");
		
		if (admin != null )
		{
		
		Trajet trajet1 =   trmetier.getTrajetById(id3);
			trajet1.setEtat("annuler");
			trmetier.updateTrajet(trajet1);
			
			
			 List<Trajet>   listTr =  trmetier.getAllTrajet();
			 model.addAttribute("listT", listTr);
			
	return "trajetsPublier";
		}
	else {
		return "login";
	}
	}
	

	@RequestMapping(value = "/updateadmin")
	public String updateadmin ( @ModelAttribute Administrateur adm ,  Locale locale,HttpSession session , Model model) {	
		Administrateur  admin  = (Administrateur) session.getAttribute("adminConnecter");
		
		if (admin != null )
		{
			
			
			Administrateur ad2 = adminmetier.getAdminById(admin.getId());
			
			
			
			ad2.setLogin(adm.getLogin());
			
			
			ad2.setPassword(adm.getPassword());
			
			
			adminmetier.updateAdmin(ad2);
			
			
			
			session.setAttribute("adminConnecter", ad2);
			
			
	return "modifierProfilea";
		}
	else {
		return "login";
	}
	}

	@RequestMapping(value = "/modifierProfilea")
	public String modifierProfilea(Locale locale,HttpSession session , Model model) {	
		Administrateur  admin  = (Administrateur) session.getAttribute("adminConnecter");
		
		if (admin != null )
		{
		
	return "modifierProfilea";
		}
	else {
		return "login";
	}
	}
	}
	

	
	


