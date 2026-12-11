# Covoiturage (Spring MVC + JSP)

Application web de covoiturage avec trois espaces : administrateur, conducteur et voyageur.

C'est un prototype scolaire écrit vers 2017 et déposé en 2022. En 2026, le code a été repris pour que les parcours fonctionnent et que l'interface soit propre, **sans changer de technologie** : Spring MVC, JSP, Hibernate, Bootstrap 3 et jQuery, comme à l'origine.

**Démo en ligne : https://portoflioborhen.vercel.app/demos/covoiturage/**

La démo en ligne n'exécute pas le code Java. C'est une réécriture statique des écrans (dossier [`demo/`](demo/)) : mêmes gabarits, même CSS et mêmes règles, avec des données fictives gardées dans le navigateur. Le détail est plus bas.

## Ce que fait l'application

- **Administrateur**
  - Tableau de bord : chiffres, trajets à valider, inscriptions en attente, graphe des trajets par statut.
  - Comptes conducteurs et voyageurs : valider une inscription, modifier, désactiver ou réactiver, supprimer (après confirmation).
  - Trajets publiés : valider ou annuler.
  - Modifier son profil.
- **Conducteur**
  - S'inscrire. Le compte est actif après validation par l'administrateur.
  - Publier, modifier et supprimer ses trajets.
  - Accepter ou refuser les demandes de réservation. Un refus libère la place.
  - Modifier son profil.
- **Voyageur**
  - S'inscrire, avec la même validation par l'administrateur.
  - Rechercher un trajet par ville de départ, ville d'arrivée et date. Seuls les trajets validés, à venir, avec des places libres et d'un conducteur actif sont proposés.
  - Réserver une place : la place est retenue et la demande part au conducteur.
  - Suivre ses réservations et les annuler. La place est alors rendue.
  - Après un refus du conducteur, refaire une demande sur le même trajet.

Les entités `Voiture`, `Message` et `Avis` existent dans le modèle mais n'ont pas d'écran. La page de messagerie, qui n'était qu'une maquette du gabarit, a été retirée.

## Stack

| Couche | Technologies |
|---|---|
| Web | Spring MVC 3.2.18, JSP + JSTL 1.2, Servlet 2.5 |
| Métier / données | Spring ORM et transactions, JPA 2.0 avec Hibernate 3.6, MySQL (connecteur 5.1) |
| Interface | Bootstrap 3.3.7, jQuery 1.11, DataTables 1.10, Morris.js, Font Awesome 4 |
| Build | Maven (packaging `war`), Java 8 |

L'architecture est en couches : contrôleurs → `metier` → `DAO` → `entities`.

## Lancer le projet

Prérequis :

- un JDK 8 ou plus récent pour compiler, et Maven 3 ;
- MySQL 5.7 ou MariaDB : le connecteur 5.1 d'origine ne gère pas l'authentification par défaut de MySQL 8 ;
- Tomcat 7, 8 ou 9 sur Java 8. Tomcat 10 et plus ne conviennent pas (espace de noms `jakarta`).

Étapes :

1. Créez une base MySQL `Covoiturage` en UTF-8.
2. Adaptez l'utilisateur et le mot de passe MySQL dans `src/main/webapp/WEB-INF/spring/root-context.xml`. Par défaut : `root`, sans mot de passe.
3. Lancez `mvn package`, puis déployez `target/pfe-1.0.0-BUILD-SNAPSHOT.war` sur Tomcat.
4. Démarrez l'application une première fois : Hibernate crée les tables.
5. Chargez le jeu de données fictif :

   ```
   mysql -u root Covoiturage < src/main/resources/data.sql
   ```

6. Ouvrez `http://localhost:8080/<contexte>/home.html`.

Comptes du jeu de données. Ils sont **fictifs** et les mots de passe sont stockés en clair, comme le faisait l'application en 2017 :

| Rôle | Login | Mot de passe |
|---|---|---|
| Administrateur | `admin` | `admin123` |
| Conducteur | `sami.bensalah` | `demo123` |
| Voyageur | `hamza.ferchichi` | `demo123` |

Tous les autres comptes du fichier utilisent aussi `demo123`. Quelques-uns sont volontairement « en attente » ou « désactivés ». Les dates des trajets sont calculées à partir du jour de l'import.

> **Ce qui a été vérifié en 2026 :** la compilation Maven (`mvn package`, JDK 21 avec une cible Java 8). L'application n'a pas été relancée sur MySQL et Tomcat, donc les JSP n'ont pas été exécutées. Les parcours ont été testés dans la démo statique, qui reprend les mêmes règles.

## Corrections de 2026 par rapport au code de 2017

- **Build**
  - Java 1.6 passe en 1.8, car un JDK actuel ne compile plus en 1.6.
  - Spring 3.1.1 passe en 3.2.18 : Spring 3.1 ne sait pas lire les classes Java 8 au démarrage. La version 3.2 gère aussi `@DateTimeFormat` sur `java.util.Date` sans Joda-Time.
  - `spring-tx`, déclaré à part en 3.2.2, suit maintenant la même version 3.2.18 que le reste de Spring. Une déclaration en double de `spring-webmvc` a été retirée.
  - Aucune autre version n'a changé et aucun framework n'a été ajouté.
  - Trois classes vides et inutilisées (`Autowired`, `Controller`, `ITrajet`) ont été supprimées.
- **Modèle et données**
  - Associations JPA réelles : un trajet appartient à un conducteur ; une réservation relie un trajet et un voyageur.
  - Ajout du nombre de places libres et de l'état des réservations.
  - Requêtes DAO corrigées, et méthodes métier qui renvoyaient `null` réparées.
  - Les places sont décomptées et rendues dans des transactions.
- **Contrôleurs**
  - `VoyageurController` compile et l'espace voyageur est complet.
  - Inscriptions avec validation par l'administrateur, et désactivation de compte.
  - Demandes de réservation côté conducteur.
  - Validation des formulaires côté serveur, messages après chaque action, redirection après envoi.
  - Contrôle qu'un conducteur ne modifie que ses propres trajets.
- **Vues**
  - JSP converties en UTF-8, avec le français corrigé.
  - Gabarits communs (`WEB-INF/views/inc/`) et menus par rôle.
  - Formulaires avec libellés, champs obligatoires et messages d'erreur.
  - Tableaux en français avec état vide.
  - Confirmation avant chaque suppression.
  - Tableaux lisibles sur tablette et téléphone : colonnes secondaires masquées sur petit écran, boutons d'action réduits à leur icône, menu d'administration replié sous 992 px.
  - Contenu de démonstration des gabarits retiré.
- **Visuels**
  - Logo et illustration de l'accueil dessinés en SVG pour le projet.
  - Avatars à initiales à la place des photos.
  - Les images d'origine des gabarits (photos et logos) ont été retirées du dépôt.
- **Aucune requête externe** : la police Google et l'image `placehold.it` des gabarits ont été retirées.
- **Jeu de données fictif** : `src/main/resources/data.sql`.

## La démo statique (`demo/`)

- Le dossier contient 21 pages HTML. Chacune est construite par `demo/js/demo.js` avec les mêmes gabarits que les vues JSP.
- Les feuilles de style et scripts du projet sont copiés dans `demo/resources/`.
- Les données fictives (6 conducteurs, 7 voyageurs, 13 trajets entre villes tunisiennes, 7 réservations) sont gardées dans le `localStorage` du navigateur, sous des clés `covoit-demo:v1:…`.
- Les dates sont relatives au jour de la visite. Les données sont recréées au bout de 2 jours pour que les trajets restent à venir : les changements d'un visiteur ne sont pas gardés au-delà.
- Le lien « Réinitialiser la démo » du bandeau « Démo · données fictives » remet les données à leur état de départ. Sur téléphone, le bandeau devient une pastille « Démo » avec une icône.
- Chaque page de connexion liste les comptes de démonstration. N'importe quel mot de passe y est accepté.
- Pour l'ouvrir en local, servez le dossier avec n'importe quel serveur statique, par exemple `python -m http.server` lancé depuis `demo/`.

## Limites connues

- Les mots de passe sont stockés en clair, et il n'y a ni protection CSRF ni tests automatisés : à ne pas utiliser en production.
- Le connecteur MySQL 5.1 et Spring 3.2 sont anciens. Ils ont été gardés volontairement pour rester sur la technologie d'origine.
- `Voiture`, `Message` et `Avis` n'ont pas d'écran.

## Crédits

L'interface est construite à partir de gabarits Bootstrap gratuits :

- **SIMINTA** de binarytheme (espace administrateur) ;
- **ZONTAL** de designbootstrap.com, licence MIT (espaces conducteur et voyageur) ;
- **Business Frontpage** de Start Bootstrap, licence MIT (page d'accueil).

Bibliothèques : Bootstrap et jQuery (MIT), DataTables (MIT), Morris.js (BSD) et Raphaël (MIT), Font Awesome 4 (police SIL OFL, CSS MIT).
