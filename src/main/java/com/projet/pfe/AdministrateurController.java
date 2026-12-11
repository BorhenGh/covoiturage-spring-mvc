package com.projet.pfe;

import java.util.ArrayList;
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

import com.projet.pfe.entities.Administrateur;
import com.projet.pfe.entities.Conducteur;
import com.projet.pfe.entities.Reservation;
import com.projet.pfe.entities.Trajet;
import com.projet.pfe.entities.User;
import com.projet.pfe.entities.Voyageur;
import com.projet.pfe.metier.IAdministrateurmetier;
import com.projet.pfe.metier.IConducteurmetier;
import com.projet.pfe.metier.IReservationmetier;
import com.projet.pfe.metier.ITrajetmetier;
import com.projet.pfe.metier.IVoyageurmetier;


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
	@Autowired
	public IReservationmetier remetier;

	private Administrateur connecte(HttpSession session) {
		return (Administrateur) session.getAttribute("adminConnecter");
	}

	private static String nomComplet(User u) {
		return u.getPrenom() + " " + u.getNom();
	}

	@RequestMapping(value = "/login")
	public String login() {
		return "login";
	}

	@RequestMapping(value = "/SeConnecter", method = RequestMethod.POST)
	public String SeConnecter(@ModelAttribute Administrateur admin, HttpSession session, Model model) {
		Administrateur admin2 = adminmetier.getAdminByloginAndPassword(admin.getLogin(), admin.getPassword());
		if (admin2 == null) {
			model.addAttribute("erreur", "Login ou mot de passe incorrect.");
			model.addAttribute("loginSaisi", admin.getLogin());
			return "login";
		}
		session.setAttribute("adminConnecter", admin2);
		return "redirect:/Accueil.html";
	}

	@RequestMapping(value = "/sedeconnecter")
	public String sedeconnecter(HttpSession session, RedirectAttributes flash) {
		session.removeAttribute("adminConnecter");
		flash.addFlashAttribute("succes", "Vous êtes déconnecté.");
		return "redirect:/login.html";
	}

	/** Tableau de bord : compteurs réels calculés à partir de la base. */
	@RequestMapping(value = "/Accueil")
	public String Accueil(HttpSession session, Model model) {
		if (connecte(session) == null) {
			return "redirect:/login.html";
		}
		List<Conducteur> listC = conmetier.getAllConducteur();
		List<Voyageur> listV = voimetier.getAllVoyageur();
		List<Trajet> listT = trmetier.getAllTrajet();
		int conducteursAttente = 0, voyageursAttente = 0;
		for (Conducteur c : listC) {
			if ("nouveau".equals(c.getEtat())) {
				conducteursAttente++;
			}
		}
		for (Voyageur v : listV) {
			if ("nouveau".equals(v.getEtat())) {
				voyageursAttente++;
			}
		}
		int trajetsValides = 0, trajetsAnnules = 0;
		List<Trajet> trajetsAValider = new ArrayList<Trajet>();
		for (Trajet t : listT) {
			if ("accepter".equals(t.getEtat())) {
				trajetsValides++;
			} else if ("annuler".equals(t.getEtat())) {
				trajetsAnnules++;
			} else {
				trajetsAValider.add(t);
			}
		}
		model.addAttribute("nbConducteurs", listC.size());
		model.addAttribute("nbVoyageurs", listV.size());
		model.addAttribute("nbTrajets", listT.size());
		List<Reservation> listR = remetier.getAllReservation();
		int reservationsAttente = 0;
		for (Reservation r : listR) {
			if ("en attente".equals(r.getEtat())) {
				reservationsAttente++;
			}
		}
		model.addAttribute("nbReservations", listR.size());
		model.addAttribute("nbReservationsAttente", reservationsAttente);
		model.addAttribute("nbConducteursAttente", conducteursAttente);
		model.addAttribute("nbVoyageursAttente", voyageursAttente);
		model.addAttribute("nbTrajetsAttente", trajetsAValider.size());
		model.addAttribute("nbTrajetsValides", trajetsValides);
		model.addAttribute("nbTrajetsAnnules", trajetsAnnules);
		model.addAttribute("trajetsAValider", trajetsAValider);
		return "Accueil";
	}

	// ---------- comptes conducteurs ----------

	@RequestMapping(value = "/CompteConducteur")
	public String CompteConducteur(HttpSession session, Model model) {
		if (connecte(session) == null) {
			return "redirect:/login.html";
		}
		model.addAttribute("listC", conmetier.getAllConducteur());
		return "CompteConducteur";
	}

	@RequestMapping(value = "/validerCond")
	public String validerCond(@RequestParam("id") int id, HttpSession session, RedirectAttributes flash) {
		return changerEtatConducteur(id, "valider", "Compte validé : %s.", session, flash);
	}

	/** Désactiver ne supprime plus le compte : il ne peut simplement plus se connecter. */
	@RequestMapping(value = "/desactiverCond")
	public String desactiverCond(@RequestParam("id") int id, HttpSession session, RedirectAttributes flash) {
		return changerEtatConducteur(id, "desactiver", "Compte désactivé : %s.", session, flash);
	}

	private String changerEtatConducteur(int id, String etat, String message, HttpSession session,
			RedirectAttributes flash) {
		if (connecte(session) == null) {
			return "redirect:/login.html";
		}
		Conducteur c = conmetier.getConducteurById(id);
		if (c != null) {
			c.setEtat(etat);
			conmetier.updateConducteur(c);
			flash.addFlashAttribute("succes", String.format(message, nomComplet(c)));
		}
		return "redirect:/CompteConducteur.html";
	}

	/** Suppression définitive (avec ses trajets) : demandée après confirmation dans la page. */
	@RequestMapping(value = "/annulerCond")
	public String annulerCond(@RequestParam("id") int id, HttpSession session, RedirectAttributes flash) {
		if (connecte(session) == null) {
			return "redirect:/login.html";
		}
		Conducteur c = conmetier.getConducteurById(id);
		if (c != null) {
			conmetier.deleteConducteur(id);
			flash.addFlashAttribute("succes", "Compte supprimé : " + nomComplet(c) + ".");
		}
		return "redirect:/CompteConducteur.html";
	}

	@RequestMapping(value = "/modifierCond")
	public String modifierCond(@RequestParam("id") int id, HttpSession session, Model model) {
		if (connecte(session) == null) {
			return "redirect:/login.html";
		}
		Conducteur c = conmetier.getConducteurById(id);
		if (c == null) {
			return "redirect:/CompteConducteur.html";
		}
		model.addAttribute("utilisateur", c);
		return "modifierCond";
	}

	@RequestMapping(value = "/updateCond", method = RequestMethod.POST)
	public String updateCond(@ModelAttribute("utilisateur") Conducteur cond, BindingResult br,
			HttpSession session, Model model, RedirectAttributes flash) {
		if (connecte(session) == null) {
			return "redirect:/login.html";
		}
		Conducteur cond2 = conmetier.getConducteurById(cond.getId());
		if (cond2 == null) {
			return "redirect:/CompteConducteur.html";
		}
		Map<String, String> erreurs = Formulaires.verifierUtilisateur(cond, br, false);
		Conducteur autre = conmetier.getConducteurByLogin(Formulaires.nettoyer(cond.getLogin()));
		if (autre != null && autre.getId() != cond2.getId()) {
			erreurs.put("login", "Ce login est déjà utilisé par un autre conducteur.");
		}
		if (!erreurs.isEmpty()) {
			model.addAttribute("erreurs", erreurs);
			return "modifierCond";
		}
		Formulaires.copierProfil(cond, cond2);
		conmetier.updateConducteur(cond2);
		flash.addFlashAttribute("succes", "Compte modifié : " + nomComplet(cond2) + ".");
		return "redirect:/CompteConducteur.html";
	}

	// ---------- comptes voyageurs ----------

	@RequestMapping(value = "/CompteVoyageur")
	public String CompteVoyageur(HttpSession session, Model model) {
		if (connecte(session) == null) {
			return "redirect:/login.html";
		}
		model.addAttribute("listV", voimetier.getAllVoyageur());
		return "CompteVoyageur";
	}

	@RequestMapping(value = "/validerVoy")
	public String validerVoy(@RequestParam("id") int id, HttpSession session, RedirectAttributes flash) {
		return changerEtatVoyageur(id, "valider", "Compte validé : %s.", session, flash);
	}

	@RequestMapping(value = "/desactiverVoy")
	public String desactiverVoy(@RequestParam("id") int id, HttpSession session, RedirectAttributes flash) {
		return changerEtatVoyageur(id, "desactiver", "Compte désactivé : %s.", session, flash);
	}

	private String changerEtatVoyageur(int id, String etat, String message, HttpSession session,
			RedirectAttributes flash) {
		if (connecte(session) == null) {
			return "redirect:/login.html";
		}
		Voyageur v = voimetier.getVoyageurById(id);
		if (v != null) {
			v.setEtat(etat);
			voimetier.updateVoyageur(v);
			flash.addFlashAttribute("succes", String.format(message, nomComplet(v)));
		}
		return "redirect:/CompteVoyageur.html";
	}

	@RequestMapping(value = "/annulerVoy")
	public String annulerVoy(@RequestParam("id") int id, HttpSession session, RedirectAttributes flash) {
		if (connecte(session) == null) {
			return "redirect:/login.html";
		}
		Voyageur v = voimetier.getVoyageurById(id);
		if (v != null) {
			voimetier.deleteVoyageur(id);
			flash.addFlashAttribute("succes", "Compte supprimé : " + nomComplet(v) + ".");
		}
		return "redirect:/CompteVoyageur.html";
	}

	@RequestMapping(value = "/modifierVoy")
	public String modifierVoy(@RequestParam("id") int id, HttpSession session, Model model) {
		if (connecte(session) == null) {
			return "redirect:/login.html";
		}
		Voyageur v = voimetier.getVoyageurById(id);
		if (v == null) {
			return "redirect:/CompteVoyageur.html";
		}
		model.addAttribute("utilisateur", v);
		return "modifierVoy";
	}

	@RequestMapping(value = "/updateVoy", method = RequestMethod.POST)
	public String updateVoy(@ModelAttribute("utilisateur") Voyageur voy, BindingResult br,
			HttpSession session, Model model, RedirectAttributes flash) {
		if (connecte(session) == null) {
			return "redirect:/login.html";
		}
		Voyageur voy2 = voimetier.getVoyageurById(voy.getId());
		if (voy2 == null) {
			return "redirect:/CompteVoyageur.html";
		}
		Map<String, String> erreurs = Formulaires.verifierUtilisateur(voy, br, false);
		Voyageur autre = voimetier.getVoyageurByLogin(Formulaires.nettoyer(voy.getLogin()));
		if (autre != null && autre.getId() != voy2.getId()) {
			erreurs.put("login", "Ce login est déjà utilisé par un autre voyageur.");
		}
		if (!erreurs.isEmpty()) {
			model.addAttribute("erreurs", erreurs);
			return "modifierVoy";
		}
		Formulaires.copierProfil(voy, voy2);
		voimetier.updateVoyageur(voy2);
		flash.addFlashAttribute("succes", "Compte modifié : " + nomComplet(voy2) + ".");
		return "redirect:/CompteVoyageur.html";
	}

	// ---------- trajets publiés ----------

	@RequestMapping(value = "/trajetsPublier")
	public String trajetsPublier(HttpSession session, Model model) {
		if (connecte(session) == null) {
			return "redirect:/login.html";
		}
		model.addAttribute("listT", trmetier.getAllTrajet());
		return "trajetsPublier";
	}

	@RequestMapping(value = "/validerTr")
	public String validerTr(@RequestParam("id") int id,
			@RequestParam(value = "retour", required = false) String retour, HttpSession session,
			RedirectAttributes flash) {
		return changerEtatTrajet(id, "accepter", "Le trajet « %s » a été validé : il est visible par les voyageurs.",
				retour, session, flash);
	}

	@RequestMapping(value = "/annulerTr")
	public String annulerTr(@RequestParam("id") int id,
			@RequestParam(value = "retour", required = false) String retour, HttpSession session,
			RedirectAttributes flash) {
		return changerEtatTrajet(id, "annuler", "Le trajet « %s » a été annulé.", retour, session, flash);
	}

	/** retour=accueil : l'action a été faite depuis le tableau de bord, on y revient. */
	private String changerEtatTrajet(int id, String etat, String message, String retour, HttpSession session,
			RedirectAttributes flash) {
		if (connecte(session) == null) {
			return "redirect:/login.html";
		}
		Trajet t = trmetier.getTrajetById(id);
		if (t != null) {
			t.setEtat(etat);
			trmetier.updateTrajet(t);
			flash.addFlashAttribute("succes", String.format(message, t.getTitre()));
		}
		return "accueil".equals(retour) ? "redirect:/Accueil.html" : "redirect:/trajetsPublier.html";
	}

	// ---------- profil administrateur ----------

	@RequestMapping(value = "/modifierProfilea")
	public String modifierProfilea(HttpSession session) {
		if (connecte(session) == null) {
			return "redirect:/login.html";
		}
		return "modifierProfilea";
	}

	@RequestMapping(value = "/updateadmin", method = RequestMethod.POST)
	public String updateadmin(@ModelAttribute Administrateur adm, HttpSession session, Model model,
			RedirectAttributes flash) {
		Administrateur admin = connecte(session);
		if (admin == null) {
			return "redirect:/login.html";
		}
		boolean loginVide = Formulaires.vide(adm.getLogin());
		boolean motDePasseTropCourt = !Formulaires.vide(adm.getPassword()) && adm.getPassword().length() < 6;
		if (loginVide || motDePasseTropCourt) {
			model.addAttribute("erreur", loginVide ? "Le login est obligatoire."
					: "Le mot de passe doit contenir au moins 6 caractères.");
			return "modifierProfilea";
		}
		Administrateur ad2 = adminmetier.getAdminById(admin.getId());
		ad2.setLogin(adm.getLogin().trim());
		if (!Formulaires.vide(adm.getPassword())) {
			ad2.setPassword(adm.getPassword());
		}
		adminmetier.updateAdmin(ad2);
		session.setAttribute("adminConnecter", ad2);
		flash.addFlashAttribute("succes", "Votre profil a été mis à jour.");
		return "redirect:/modifierProfilea.html";
	}
}
