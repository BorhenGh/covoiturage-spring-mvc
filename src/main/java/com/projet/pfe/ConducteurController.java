package com.projet.pfe;



import java.util.Date;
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

import com.projet.pfe.entities.Conducteur;
import com.projet.pfe.entities.Reservation;
import com.projet.pfe.entities.Trajet;
import com.projet.pfe.metier.IConducteurmetier;
import com.projet.pfe.metier.IReservationmetier;
import com.projet.pfe.metier.ITrajetmetier;
@Controller
public class ConducteurController {



	@Autowired
	public IConducteurmetier conmetier;
	@Autowired
	public ITrajetmetier trmetier;
	@Autowired
	public IReservationmetier remetier;

	private Conducteur connecte(HttpSession session) {
		return (Conducteur) session.getAttribute("conducConnecter");
	}

	/** Le trajet existe et appartient au conducteur connecté. */
	private static boolean estAMoi(Trajet t, Conducteur c) {
		return t != null && t.getConducteur() != null && t.getConducteur().getId() == c.getId();
	}

	@RequestMapping(value = "/loginC")
	public String loginC() {
		return "loginC";
	}

	@RequestMapping(value = "/SeConnecterC", method = RequestMethod.POST)
	public String SeConnecterC(@ModelAttribute Conducteur conduc, HttpSession session, Model model) {
		Conducteur conduc2 = conmetier.getConducteurByloginAndPassword(conduc.getLogin(), conduc.getPassword());
		String erreur = null;
		if (conduc2 == null) {
			erreur = "Login ou mot de passe incorrect.";
		} else if ("nouveau".equals(conduc2.getEtat())) {
			erreur = "Votre compte est en attente de validation par l'administrateur.";
		} else if (!"valider".equals(conduc2.getEtat())) {
			erreur = "Votre compte est désactivé. Contactez l'administrateur.";
		}
		if (erreur != null) {
			model.addAttribute("erreur", erreur);
			model.addAttribute("loginSaisi", conduc.getLogin());
			return "loginC";
		}
		session.setAttribute("conducConnecter", conduc2);
		return "redirect:/AccueilC.html";
	}

	@RequestMapping(value = "/sedeconnecterC")
	public String sedeconnecterC(HttpSession session, RedirectAttributes flash) {
		session.removeAttribute("conducConnecter");
		flash.addFlashAttribute("succes", "Vous êtes déconnecté.");
		return "redirect:/loginC.html";
	}

	/** Accueil du conducteur : ses chiffres et ses prochains trajets. */
	@RequestMapping(value = "/AccueilC")
	public String AccueilC(HttpSession session, Model model) {
		Conducteur c = connecte(session);
		if (c == null) {
			return "redirect:/loginC.html";
		}
		List<Trajet> listT = trmetier.getAllTrajetByConducteur(c.getId());
		Date aujourdhui = Formulaires.aujourdhui();
		int aVenir = 0, enAttente = 0;
		for (Trajet t : listT) {
			if (t.getDate_depart() != null && !t.getDate_depart().before(aujourdhui)) {
				aVenir++;
			}
			if ("en attente".equals(t.getEtat())) {
				enAttente++;
			}
		}
		int demandes = 0;
		for (Reservation r : remetier.getAllReservationByConducteur(c.getId())) {
			if ("en attente".equals(r.getEtat())) {
				demandes++;
			}
		}
		model.addAttribute("nbTrajets", listT.size());
		model.addAttribute("nbTrajetsAVenir", aVenir);
		model.addAttribute("nbTrajetsAttente", enAttente);
		model.addAttribute("nbDemandes", demandes);
		return "AccueilC";
	}

	// ---------- mes trajets ----------

	@RequestMapping(value = "/Gtrajet")
	public String Gtrajet(HttpSession session, Model model) {
		Conducteur c = connecte(session);
		if (c == null) {
			return "redirect:/loginC.html";
		}
		model.addAttribute("listT", trmetier.getAllTrajetByConducteur(c.getId()));
		return "Gtrajet";
	}

	@RequestMapping(value = "/supprimerTr")
	public String supprimerTr(@RequestParam("id") int id, HttpSession session, RedirectAttributes flash) {
		Conducteur c = connecte(session);
		if (c == null) {
			return "redirect:/loginC.html";
		}
		Trajet t = trmetier.getTrajetById(id);
		if (estAMoi(t, c)) {
			trmetier.deleteTrajet(id);
			flash.addFlashAttribute("succes", "Le trajet « " + t.getTitre() + " » a été supprimé.");
		}
		return "redirect:/Gtrajet.html";
	}

	@RequestMapping(value = "/ajouterTr")
	public String ajoutertr(HttpSession session, Model model) {
		if (connecte(session) == null) {
			return "redirect:/loginC.html";
		}
		Trajet t = new Trajet();
		t.setNb_places(3);
		model.addAttribute("trajet", t);
		return "ajoutertr";
	}

	/** Publication : le trajet attend la validation de l'administrateur avant d'être visible. */
	@RequestMapping(value = "/insertT", method = RequestMethod.POST)
	public String ins(@ModelAttribute("trajet") Trajet t, BindingResult br, HttpSession session, Model model,
			RedirectAttributes flash) {
		Conducteur c = connecte(session);
		if (c == null) {
			return "redirect:/loginC.html";
		}
		Map<String, String> erreurs = Formulaires.verifierTrajet(t, br);
		if (!erreurs.isEmpty()) {
			model.addAttribute("erreurs", erreurs);
			return "ajoutertr";
		}
		Trajet nouveau = new Trajet();
		Formulaires.copierTrajet(t, nouveau);
		nouveau.setConducteur(c);
		nouveau.setEtat("en attente");
		trmetier.insertTrajet(nouveau);
		flash.addFlashAttribute("succes", "Votre trajet « " + nouveau.getTitre()
				+ " » a été publié. Il sera visible par les voyageurs après validation par l'administrateur.");
		return "redirect:/Gtrajet.html";
	}

	@RequestMapping(value = "/modifierTr")
	public String modifierTr(@RequestParam("id") int id, HttpSession session, Model model) {
		Conducteur c = connecte(session);
		if (c == null) {
			return "redirect:/loginC.html";
		}
		Trajet t = trmetier.getTrajetById(id);
		if (!estAMoi(t, c)) {
			return "redirect:/Gtrajet.html";
		}
		model.addAttribute("trajet", t);
		return "ajoutertr";
	}

	@RequestMapping(value = "/updateTr", method = RequestMethod.POST)
	public String updateTr(@ModelAttribute("trajet") Trajet t, BindingResult br, HttpSession session, Model model,
			RedirectAttributes flash) {
		Conducteur c = connecte(session);
		if (c == null) {
			return "redirect:/loginC.html";
		}
		Trajet t2 = trmetier.getTrajetById(t.getId());
		if (!estAMoi(t2, c)) {
			return "redirect:/Gtrajet.html";
		}
		Map<String, String> erreurs = Formulaires.verifierTrajet(t, br);
		if (!erreurs.isEmpty()) {
			model.addAttribute("erreurs", erreurs);
			return "ajoutertr";
		}
		Formulaires.copierTrajet(t, t2);
		trmetier.updateTrajet(t2);
		flash.addFlashAttribute("succes", "Le trajet « " + t2.getTitre() + " » a été modifié.");
		return "redirect:/Gtrajet.html";
	}

	// ---------- demandes de réservation ----------

	@RequestMapping(value = "/Gdemande")
	public String Gdemande(HttpSession session, Model model) {
		Conducteur c = connecte(session);
		if (c == null) {
			return "redirect:/loginC.html";
		}
		model.addAttribute("listR", remetier.getAllReservationByConducteur(c.getId()));
		return "Gdemande";
	}

	@RequestMapping(value = "/accepterDemande")
	public String accepterDemande(@RequestParam("id") int id, HttpSession session, RedirectAttributes flash) {
		Conducteur c = connecte(session);
		if (c == null) {
			return "redirect:/loginC.html";
		}
		Reservation r = remetier.getReservationById(id);
		if (r != null && estAMoi(r.getTrajet(), c)) {
			remetier.accepterReservation(id);
			flash.addFlashAttribute("succes", "Demande acceptée : " + r.getVoyageur().getPrenom() + " "
					+ r.getVoyageur().getNom() + ", " + r.getTrajet().getTitre() + ".");
		}
		return "redirect:/Gdemande.html";
	}

	@RequestMapping(value = "/refuserDemande")
	public String refuserDemande(@RequestParam("id") int id, HttpSession session, RedirectAttributes flash) {
		Conducteur c = connecte(session);
		if (c == null) {
			return "redirect:/loginC.html";
		}
		Reservation r = remetier.getReservationById(id);
		if (r != null && estAMoi(r.getTrajet(), c)) {
			remetier.refuserReservation(id);
			flash.addFlashAttribute("succes", "Demande refusée : " + r.getVoyageur().getPrenom() + " "
					+ r.getVoyageur().getNom() + ", " + r.getTrajet().getTitre() + ". La place est de nouveau libre.");
		}
		return "redirect:/Gdemande.html";
	}

	// ---------- profil (remplace les routes modifiertr / updatetr cassées) ----------

	@RequestMapping(value = "/modifierProfilC")
	public String modifierProfilC(HttpSession session, Model model) {
		Conducteur c = connecte(session);
		if (c == null) {
			return "redirect:/loginC.html";
		}
		model.addAttribute("utilisateur", conmetier.getConducteurById(c.getId()));
		return "modifierProfilC";
	}

	@RequestMapping(value = "/updateProfilC", method = RequestMethod.POST)
	public String updateProfilC(@ModelAttribute("utilisateur") Conducteur form, BindingResult br,
			HttpSession session, Model model, RedirectAttributes flash) {
		Conducteur c = connecte(session);
		if (c == null) {
			return "redirect:/loginC.html";
		}
		Map<String, String> erreurs = Formulaires.verifierUtilisateur(form, br, false);
		Conducteur autre = conmetier.getConducteurByLogin(Formulaires.nettoyer(form.getLogin()));
		if (autre != null && autre.getId() != c.getId()) {
			erreurs.put("login", "Ce login est déjà utilisé.");
		}
		if (!erreurs.isEmpty()) {
			model.addAttribute("erreurs", erreurs);
			return "modifierProfilC";
		}
		Conducteur c2 = conmetier.getConducteurById(c.getId());
		Formulaires.copierProfil(form, c2);
		conmetier.updateConducteur(c2);
		session.setAttribute("conducConnecter", c2);
		flash.addFlashAttribute("succes", "Votre profil a été mis à jour.");
		return "redirect:/modifierProfilC.html";
	}

	// ---------- inscription d'un conducteur ----------

	@RequestMapping(value = "/Sinscrire")
	public String Sinscrire(Model model) {
		model.addAttribute("role", "conducteur");
		model.addAttribute("utilisateur", new Conducteur());
		return "Sinscrire";
	}

	@RequestMapping(value = "/inscrireC", method = RequestMethod.POST)
	public String inscrireC(@ModelAttribute("utilisateur") Conducteur c, BindingResult br,
			@RequestParam(value = "confirmation", required = false) String confirmation, Model model,
			RedirectAttributes flash) {
		Map<String, String> erreurs = Formulaires.verifierUtilisateur(c, br, true);
		if (!erreurs.containsKey("password") && !c.getPassword().equals(confirmation)) {
			erreurs.put("confirmation", "Les deux mots de passe ne correspondent pas.");
		}
		if (!erreurs.containsKey("login") && conmetier.getConducteurByLogin(c.getLogin().trim()) != null) {
			erreurs.put("login", "Ce login est déjà utilisé.");
		}
		if (!erreurs.isEmpty()) {
			model.addAttribute("role", "conducteur");
			model.addAttribute("erreurs", erreurs);
			return "Sinscrire";
		}
		Conducteur nouveau = new Conducteur();
		Formulaires.copierProfil(c, nouveau);
		nouveau.setEtat("nouveau");
		conmetier.insertConducteur(nouveau);
		flash.addFlashAttribute("succes",
				"Inscription enregistrée. Vous pourrez vous connecter dès que l'administrateur aura validé votre compte.");
		return "redirect:/loginC.html";
	}
}
