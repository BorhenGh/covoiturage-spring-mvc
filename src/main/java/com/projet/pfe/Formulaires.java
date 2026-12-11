package com.projet.pfe;

import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.validation.BindingResult;

import com.projet.pfe.entities.Trajet;
import com.projet.pfe.entities.User;

/**
 * Contrôles des formulaires (messages en français affichés sous chaque champ).
 * Les clés de la map sont les noms des champs du formulaire.
 */
final class Formulaires {

	private Formulaires() {
	}

	static boolean vide(String s) {
		return s == null || s.trim().length() == 0;
	}

	static String nettoyer(String s) {
		return s == null ? null : s.trim();
	}

	/** Inscription, modification d'un compte ou du profil. */
	static Map<String, String> verifierUtilisateur(User u, BindingResult br, boolean motDePasseObligatoire) {
		Map<String, String> erreurs = new LinkedHashMap<String, String>();
		if (vide(u.getNom())) {
			erreurs.put("nom", "Le nom est obligatoire.");
		}
		if (vide(u.getPrenom())) {
			erreurs.put("prenom", "Le prénom est obligatoire.");
		}
		if (br.hasFieldErrors("age") || u.getAge() < 18 || u.getAge() > 99) {
			erreurs.put("age", "L'âge doit être compris entre 18 et 99 ans.");
		}
		if (br.hasFieldErrors("cin") || u.getCin() <= 0 || u.getCin() > 99999999) {
			erreurs.put("cin", "Le numéro de CIN doit contenir 8 chiffres.");
		}
		if (vide(u.getMail()) || !u.getMail().trim().matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
			erreurs.put("mail", "L'adresse e-mail n'est pas valide.");
		}
		if (vide(u.getLogin()) || u.getLogin().trim().length() < 3) {
			erreurs.put("login", "Le login doit contenir au moins 3 caractères.");
		}
		boolean motDePasseSaisi = !vide(u.getPassword());
		if ((motDePasseObligatoire || motDePasseSaisi)
				&& (!motDePasseSaisi || u.getPassword().length() < 6)) {
			erreurs.put("password", "Le mot de passe doit contenir au moins 6 caractères.");
		}
		return erreurs;
	}

	/** Copie les champs du formulaire ; le mot de passe n'est changé que s'il est saisi. */
	static void copierProfil(User source, User cible) {
		cible.setNom(nettoyer(source.getNom()));
		cible.setPrenom(nettoyer(source.getPrenom()));
		cible.setAge(source.getAge());
		cible.setCin(source.getCin());
		cible.setVille(nettoyer(source.getVille()));
		cible.setAdresse(nettoyer(source.getAdresse()));
		cible.setMail(nettoyer(source.getMail()));
		cible.setLogin(nettoyer(source.getLogin()));
		if (!vide(source.getPassword())) {
			cible.setPassword(source.getPassword());
		}
	}

	/** Publication ou modification d'un trajet. */
	static Map<String, String> verifierTrajet(Trajet t, BindingResult br) {
		Map<String, String> erreurs = new LinkedHashMap<String, String>();
		if (vide(t.getLieu_depart())) {
			erreurs.put("lieu_depart", "La ville de départ est obligatoire.");
		}
		if (vide(t.getLieu_arrivee())) {
			erreurs.put("lieu_arrivee", "La ville d'arrivée est obligatoire.");
		} else if (!vide(t.getLieu_depart())
				&& t.getLieu_depart().trim().equalsIgnoreCase(t.getLieu_arrivee().trim())) {
			erreurs.put("lieu_arrivee", "La ville d'arrivée doit être différente de la ville de départ.");
		}
		if (br.hasFieldErrors("date_depart") || t.getDate_depart() == null) {
			erreurs.put("date_depart", "La date de départ est obligatoire.");
		} else if (t.getDate_depart().before(aujourdhui())) {
			erreurs.put("date_depart", "La date de départ ne peut pas être dans le passé.");
		}
		if (br.hasFieldErrors("date_arrivee") || t.getDate_arrivee() == null) {
			erreurs.put("date_arrivee", "La date d'arrivée est obligatoire.");
		} else if (t.getDate_depart() != null && t.getDate_arrivee().before(t.getDate_depart())) {
			erreurs.put("date_arrivee", "La date d'arrivée doit être après la date de départ.");
		}
		if (br.hasFieldErrors("distance") || t.getDistance() < 1 || t.getDistance() > 2000) {
			erreurs.put("distance", "La distance doit être comprise entre 1 et 2000 km.");
		}
		if (br.hasFieldErrors("nb_places") || t.getNb_places() < 1 || t.getNb_places() > 8) {
			erreurs.put("nb_places", "Le nombre de places doit être compris entre 1 et 8.");
		}
		if (t.getDesc_trajet() != null && t.getDesc_trajet().length() > 255) {
			erreurs.put("desc_trajet", "La description ne doit pas dépasser 255 caractères.");
		}
		return erreurs;
	}

	/** Copie les champs saisis dans le trajet enregistré ; titre par défaut « Départ → Arrivée ». */
	static void copierTrajet(Trajet source, Trajet cible) {
		cible.setLieu_depart(nettoyer(source.getLieu_depart()));
		cible.setLieu_arrivee(nettoyer(source.getLieu_arrivee()));
		cible.setDate_depart(source.getDate_depart());
		cible.setDate_arrivee(source.getDate_arrivee());
		cible.setDistance(source.getDistance());
		cible.setNb_places(source.getNb_places());
		cible.setLieu(nettoyer(source.getLieu()));
		cible.setDesc_trajet(nettoyer(source.getDesc_trajet()));
		cible.setTitre(vide(source.getTitre())
				? cible.getLieu_depart() + " → " + cible.getLieu_arrivee()
				: source.getTitre().trim());
	}

	/** Date du jour à minuit. */
	static Date aujourdhui() {
		Calendar c = Calendar.getInstance();
		c.set(Calendar.HOUR_OF_DAY, 0);
		c.set(Calendar.MINUTE, 0);
		c.set(Calendar.SECOND, 0);
		c.set(Calendar.MILLISECOND, 0);
		return c.getTime();
	}
}
