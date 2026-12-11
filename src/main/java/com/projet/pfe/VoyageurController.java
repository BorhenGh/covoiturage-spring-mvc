package com.projet.pfe;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.projet.pfe.entities.Reservation;
import com.projet.pfe.entities.Trajet;
import com.projet.pfe.entities.Voyageur;
import com.projet.pfe.metier.IReservationmetier;
import com.projet.pfe.metier.ITrajetmetier;
import com.projet.pfe.metier.IVoyageurmetier;

@Controller
public class VoyageurController {
	@Autowired
	public IVoyageurmetier voimetier;
	@Autowired
	public ITrajetmetier trmetier;
	@Autowired
	public IReservationmetier remetier;

	private Voyageur connecte(HttpSession session) {
		return (Voyageur) session.getAttribute("voyConnecter");
	}

	@RequestMapping(value = "/loginV")
	public String loginV() {
		return "loginV";
	}

	@RequestMapping(value = "/SeConnecterV", method = RequestMethod.POST)
	public String SeConnecterV(@ModelAttribute Voyageur voya, HttpSession session, Model model) {
		Voyageur voyag = voimetier.getVoyageurByloginAndPassword(voya.getLogin(), voya.getPassword());
		String erreur = null;
		if (voyag == null) {
			erreur = "Login ou mot de passe incorrect.";
		} else if ("nouveau".equals(voyag.getEtat())) {
			erreur = "Votre compte est en attente de validation par l'administrateur.";
		} else if (!"valider".equals(voyag.getEtat())) {
			erreur = "Votre compte est désactivé. Contactez l'administrateur.";
		}
		if (erreur != null) {
			model.addAttribute("erreur", erreur);
			model.addAttribute("loginSaisi", voya.getLogin());
			return "loginV";
		}
		session.setAttribute("voyConnecter", voyag);
		return "redirect:/AccueilV.html";
	}

	@RequestMapping(value = "/sedeconnecterV")
	public String sedeconnecterV(HttpSession session, RedirectAttributes flash) {
		session.removeAttribute("voyConnecter");
		flash.addFlashAttribute("succes", "Vous êtes déconnecté.");
		return "redirect:/loginV.html";
	}

	/** Recherche de trajets (départ, arrivée, date) : sans critère, tous les trajets à venir. */
	@RequestMapping(value = "/AccueilV")
	public String AccueilV(@RequestParam(value = "depart", required = false) String depart,
			@RequestParam(value = "arrivee", required = false) String arrivee,
			@RequestParam(value = "date", required = false) String date, HttpSession session, Model model) {
		Voyageur v = connecte(session);
		if (v == null) {
			return "redirect:/loginV.html";
		}
		Date jour = null;
		if (!Formulaires.vide(date)) {
			try {
				SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
				format.setLenient(false);
				jour = format.parse(date.trim());
			} catch (ParseException e) {
				model.addAttribute("erreur", "La date saisie n'est pas valide : elle n'a pas été prise en compte.");
			}
		}
		List<Trajet> listT = trmetier.rechercherTrajets(depart, arrivee, jour);
		// trajets déjà réservés par ce voyageur (pour ne pas proposer « Réserver » deux fois) ;
		// après un refus, le voyageur peut refaire une demande
		Map<Integer, Boolean> dejaReserves = new HashMap<Integer, Boolean>();
		for (Reservation r : remetier.getAllReservationByVoyageur(v.getId())) {
			if (!"refusee".equals(r.getEtat())) {
				dejaReserves.put(r.getTrajet().getId(), Boolean.TRUE);
			}
		}
		model.addAttribute("listT", listT);
		model.addAttribute("dejaReserves", dejaReserves);
		model.addAttribute("depart", depart);
		model.addAttribute("arrivee", arrivee);
		model.addAttribute("date", jour == null ? null : date);
		model.addAttribute("recherche", !Formulaires.vide(depart) || !Formulaires.vide(arrivee) || jour != null);
		return "AccueilV";
	}

	@RequestMapping(value = "/reserverTr", method = RequestMethod.POST)
	public String reserverTr(@RequestParam("id") int id,
			@RequestParam(value = "message", required = false) String message, HttpSession session,
			RedirectAttributes flash) {
		Voyageur v = connecte(session);
		if (v == null) {
			return "redirect:/loginV.html";
		}
		Trajet t = trmetier.getTrajetById(id);
		String erreur = null;
		List<Integer> refusees = new ArrayList<Integer>();
		if (t == null || !"accepter".equals(t.getEtat())) {
			erreur = "Ce trajet n'est plus disponible.";
		} else if (t.getNb_places() <= 0) {
			erreur = "Il n'y a plus de place libre sur ce trajet.";
		} else {
			for (Reservation r : remetier.getAllReservationByVoyageur(v.getId())) {
				if (r.getTrajet().getId() != id) {
					continue;
				}
				if ("refusee".equals(r.getEtat())) {
					refusees.add(r.getId());
				} else {
					erreur = "Vous avez déjà réservé une place sur ce trajet.";
				}
			}
		}
		if (erreur != null) {
			flash.addFlashAttribute("erreur", erreur);
			return "redirect:/AccueilV.html";
		}
		// la nouvelle demande remplace une ancienne demande refusée sur le même trajet
		for (Integer ancienne : refusees) {
			remetier.annulerReservation(ancienne);
		}
		Reservation r = new Reservation(new Date(), Formulaires.nettoyer(message));
		r.setTrajet(t);
		r.setVoyageur(v);
		remetier.reserverPlace(r);
		flash.addFlashAttribute("succes", "Votre demande de réservation pour « " + t.getTitre()
				+ " » a été envoyée au conducteur.");
		return "redirect:/mesReservations.html";
	}

	@RequestMapping(value = "/mesReservations")
	public String mesReservations(HttpSession session, Model model) {
		Voyageur v = connecte(session);
		if (v == null) {
			return "redirect:/loginV.html";
		}
		model.addAttribute("listR", remetier.getAllReservationByVoyageur(v.getId()));
		return "mesReservations";
	}

	@RequestMapping(value = "/annulerReservation")
	public String annulerReservation(@RequestParam("id") int id, HttpSession session, RedirectAttributes flash) {
		Voyageur v = connecte(session);
		if (v == null) {
			return "redirect:/loginV.html";
		}
		Reservation r = remetier.getReservationById(id);
		if (r != null && r.getVoyageur().getId() == v.getId()) {
			String titre = r.getTrajet().getTitre();
			boolean refusee = "refusee".equals(r.getEtat());
			remetier.annulerReservation(id);
			flash.addFlashAttribute("succes", refusee
					? "La demande refusée pour « " + titre + " » a été retirée de votre liste."
					: "Votre réservation pour « " + titre + " » a été annulée.");
		}
		return "redirect:/mesReservations.html";
	}

	// ---------- inscription d'un voyageur ----------

	@RequestMapping(value = "/SinscrireV")
	public String SinscrireV(Model model) {
		model.addAttribute("role", "voyageur");
		model.addAttribute("utilisateur", new Voyageur());
		return "Sinscrire";
	}

	@RequestMapping(value = "/inscrireV", method = RequestMethod.POST)
	public String inscrireV(@ModelAttribute("utilisateur") Voyageur v, BindingResult br,
			@RequestParam(value = "confirmation", required = false) String confirmation, Model model,
			RedirectAttributes flash) {
		Map<String, String> erreurs = Formulaires.verifierUtilisateur(v, br, true);
		if (!erreurs.containsKey("password") && !v.getPassword().equals(confirmation)) {
			erreurs.put("confirmation", "Les deux mots de passe ne correspondent pas.");
		}
		if (!erreurs.containsKey("login") && voimetier.getVoyageurByLogin(v.getLogin().trim()) != null) {
			erreurs.put("login", "Ce login est déjà utilisé.");
		}
		if (!erreurs.isEmpty()) {
			model.addAttribute("role", "voyageur");
			model.addAttribute("erreurs", erreurs);
			return "Sinscrire";
		}
		Voyageur nouveau = new Voyageur();
		Formulaires.copierProfil(v, nouveau);
		nouveau.setEtat("nouveau");
		voimetier.insertVoyageur(nouveau);
		flash.addFlashAttribute("succes",
				"Inscription enregistrée. Vous pourrez vous connecter dès que l'administrateur aura validé votre compte.");
		return "redirect:/loginV.html";
	}
}
