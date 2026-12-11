# Covoiturage (Spring MVC + JSP)

Prototype scolaire d'une application web de covoiturage, avec trois espaces : administrateur, conducteur et voyageur.

> État : prototype inachevé, déposé en mai 2022. L'espace administrateur est le plus avancé. Ce dépôt est gardé comme trace d'un premier projet Java en couches, pas comme application prête à l'emploi.

## Ce que fait l'application

- **Administrateur** : valider, modifier ou supprimer les comptes conducteurs et voyageurs, valider ou annuler les trajets publiés, modifier son profil.
- **Conducteur** : voir ses trajets, publier un trajet, supprimer un trajet.
- **Voyageur** : connexion seulement (la recherche et la réservation ne sont pas faites).

Le modèle prévoit aussi les réservations, les voitures, les messages et les avis (entités et DAO présents, sans écran).

## Stack

| Couche | Technologies |
|---|---|
| Web | Spring MVC 3.1, JSP + JSTL, Servlet 2.5 |
| Métier / données | Spring ORM, JPA 2.0 avec Hibernate 3.6, MySQL |
| Interface | Bootstrap 3, jQuery, DataTables |
| Build | Maven (packaging `war`), Java 1.6 |

Architecture en couches : `controllers` → `metier` → `DAO` → `entities`.

## Lancer le projet

1. Créer une base MySQL nommée `Covoiturage` (les tables sont créées au démarrage par Hibernate).
2. Adapter l'utilisateur et le mot de passe MySQL dans `src/main/webapp/WEB-INF/spring/root-context.xml`.
3. `mvn package`, puis déployer le `war` sur Tomcat 7 ou 8.
4. Insérer un premier administrateur dans la base : il n'y a pas de jeu de données initial.

## Limites connues

- `VoyageurController` ne compile pas en l'état (imports manquants).
- L'inscription et l'espace voyageur ne sont pas câblés.
- Plusieurs pages contiennent encore du contenu des gabarits d'origine.
- Les mots de passe sont stockés en clair : à ne pas utiliser en production.

## Crédits

Interface construite à partir de gabarits Bootstrap gratuits : SIMINTA et ZONTAL (designbootstrap.com), et Business Frontpage (Start Bootstrap, licence MIT).
