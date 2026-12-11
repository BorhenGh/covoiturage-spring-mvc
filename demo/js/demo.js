/*
 * Covoiturage : démo statique (sans serveur).
 *
 * Réécriture en JavaScript des écrans JSP du projet (src/main/webapp/WEB-INF/views).
 * Les données sont fictives et restent dans le navigateur (localStorage, clés
 * « covoit-demo:v1:… »). Même pile que l'application : jQuery 1.11, Bootstrap 3,
 * DataTables et Morris ; resources/js/covoit.js est repris tel quel.
 *
 * Chaque page HTML porte data-page="…" sur <body> ; ce script construit la page
 * (mêmes gabarits que les fichiers inc/*.jspf) puis gère les formulaires et les
 * actions comme le feraient les contrôleurs Spring (message flash + redirection).
 */
(function ($, window, document) {
    'use strict';

    /* ================================================================
     * Stockage
     * ================================================================ */

    var VERSION = 1;
    var PREFIXE = 'covoit-demo:';
    var CLE = PREFIXE + 'v' + VERSION + ':';
    var CLE_DONNEES = CLE + 'donnees';
    var CLE_SESSION = CLE + 'session';
    var CLE_FLASH = CLE + 'flash';
    var JOURS_CONSERVATION = 2; // au-delà, les données sont recréées (dates relatives à aujourd'hui)
    var memoire = {};

    function lire(cle) {
        try {
            var v = window.localStorage.getItem(cle);
            return v ? JSON.parse(v) : null;
        } catch (err) {
            return memoire.hasOwnProperty(cle) ? memoire[cle] : null;
        }
    }

    function ecrire(cle, valeur) {
        memoire[cle] = valeur;
        try {
            window.localStorage.setItem(cle, JSON.stringify(valeur));
        } catch (err) {
            // stockage indisponible : la démo garde les données le temps de la page
        }
    }

    function effacer(cle) {
        delete memoire[cle];
        try {
            window.localStorage.removeItem(cle);
        } catch (err) {
            // rien à faire
        }
    }

    /* Les clés d'une ancienne version de la démo sont supprimées. */
    function nettoyerAnciennesVersions() {
        try {
            var s = window.localStorage, anciennes = [], i, k;
            for (i = 0; i < s.length; i++) {
                k = s.key(i);
                if (k && k.indexOf(PREFIXE) === 0 && k.indexOf(CLE) !== 0) {
                    anciennes.push(k);
                }
            }
            for (i = 0; i < anciennes.length; i++) {
                s.removeItem(anciennes[i]);
            }
        } catch (err) {
            // rien à faire
        }
    }

    /* ================================================================
     * Dates (format ISO aaaa-mm-jj dans les données)
     * ================================================================ */

    var JOURS = ['dim.', 'lun.', 'mar.', 'mer.', 'jeu.', 'ven.', 'sam.'];

    function deux(n) {
        return (n < 10 ? '0' : '') + n;
    }

    function versIso(d) {
        return d.getFullYear() + '-' + deux(d.getMonth() + 1) + '-' + deux(d.getDate());
    }

    function jour(decalage) {
        var d = new Date();
        d.setHours(12, 0, 0, 0);
        d.setDate(d.getDate() + decalage);
        return versIso(d);
    }

    function versDate(iso) {
        var p = iso.split('-');
        return new Date(+p[0], +p[1] - 1, +p[2], 12);
    }

    function isoValide(s) {
        return /^\d{4}-\d{2}-\d{2}$/.test(s || '') && versIso(versDate(s)) === s;
    }

    function dateFr(iso) {
        if (!iso) {
            return '';
        }
        var p = iso.split('-');
        return p[2] + '/' + p[1] + '/' + p[0];
    }

    function dateLongue(iso) {
        return JOURS[versDate(iso).getDay()] + ' ' + dateFr(iso);
    }

    function instantIso(ms) {
        var d = new Date(ms);
        return versIso(d) + ' ' + deux(d.getHours()) + ':' + deux(d.getMinutes());
    }

    function instantFr(ms, avecHeure) {
        var d = new Date(ms);
        var t = deux(d.getDate()) + '/' + deux(d.getMonth() + 1) + '/' + d.getFullYear();
        return avecHeure ? t + ' à ' + deux(d.getHours()) + ':' + deux(d.getMinutes()) : t;
    }

    /* ================================================================
     * Données fictives (mêmes que src/main/resources/data.sql)
     * ================================================================ */

    function graine() {
        var H = 3600 * 1000, maintenant = new Date().getTime();

        function u(id, role, nom, prenom, etat, cin, age, ville, adresse, login) {
            return {
                id: id, role: role, nom: nom, prenom: prenom, etat: etat, cin: cin, age: age,
                ville: ville, adresse: adresse, mail: login + '@example.com', login: login
            };
        }

        function t(id, conducteur, depart, arrivee, lieu, decalage, distance, places, desc, etat) {
            return {
                id: id, conducteur: conducteur, depart: depart, arrivee: arrivee, titre: depart + ' → ' + arrivee,
                lieu: lieu, dateDepart: jour(decalage), dateArrivee: jour(decalage), distance: distance,
                places: places, desc: desc, etat: etat
            };
        }

        function r(id, trajet, voyageur, heures, message, etat) {
            return { id: id, trajet: trajet, voyageur: voyageur, date: maintenant - heures * H, message: message, etat: etat };
        }

        return {
            version: VERSION,
            creeLe: jour(0),
            suivant: { utilisateur: 15, trajet: 14, reservation: 8 },
            utilisateurs: [
                u(1, 'admin', 'Administrateur', 'Compte', 'valider', 1000001, 40, 'Tunis', 'Siège (adresse fictive)', 'admin'),
                u(2, 'conducteur', 'Ben Salah', 'Sami', 'valider', 8451236, 34, 'Tunis', 'Rue de Marseille, Tunis', 'sami.bensalah'),
                u(3, 'conducteur', 'Trabelsi', 'Amira', 'valider', 7523914, 29, 'Sousse', 'Avenue Habib Bourguiba, Sousse', 'amira.trabelsi'),
                u(4, 'conducteur', 'Jaziri', 'Karim', 'valider', 5219874, 41, 'Sfax', 'Route de Tunis km 3, Sfax', 'karim.jaziri'),
                u(5, 'conducteur', 'Chaabane', 'Nour', 'valider', 9347812, 26, 'Nabeul', 'Avenue Farhat Hached, Nabeul', 'nour.chaabane'),
                u(6, 'conducteur', 'Mejri', 'Walid', 'desactiver', 6128457, 38, 'Bizerte', 'Rue d\'Espagne, Bizerte', 'walid.mejri'),
                u(7, 'conducteur', 'Gharbi', 'Ines', 'nouveau', 8896321, 31, 'Monastir', 'Route de la Corniche, Monastir', 'ines.gharbi'),
                u(8, 'voyageur', 'Ferchichi', 'Hamza', 'valider', 11203458, 24, 'Tunis', 'Cité El Khadra, Tunis', 'hamza.ferchichi'),
                u(9, 'voyageur', 'Ayari', 'Mariem', 'valider', 12457893, 22, 'Sousse', 'Rue de Paris, Sousse', 'mariem.ayari'),
                u(10, 'voyageur', 'Dridi', 'Oussama', 'valider', 10984532, 27, 'Sfax', 'Avenue Hédi Chaker, Sfax', 'oussama.dridi'),
                u(11, 'voyageur', 'Khelifi', 'Salma', 'valider', 9781236, 30, 'Tunis', 'Rue de Rome, Tunis', 'salma.khelifi'),
                u(12, 'voyageur', 'Laabidi', 'Aymen', 'valider', 7415963, 35, 'Kairouan', 'Avenue de la République, Kairouan', 'aymen.laabidi'),
                u(13, 'voyageur', 'Jlassi', 'Rania', 'nouveau', 13574268, 21, 'Monastir', 'Rue Ibn Khaldoun, Monastir', 'rania.jlassi'),
                u(14, 'voyageur', 'Sassi', 'Mehdi', 'nouveau', 11478523, 28, 'Bizerte', 'Corniche de Bizerte', 'mehdi.sassi')
            ],
            trajets: [
                t(1, 2, 'Tunis', 'Sousse', 'Gare routière Bab Saadoun', 2, 140, 2, 'Départ à 7h30 par l\'autoroute A1. Un bagage cabine par personne.', 'accepter'),
                t(2, 2, 'Tunis', 'Bizerte', 'Place Pasteur', 5, 65, 3, 'Départ à 17h. Retour possible le dimanche soir.', 'accepter'),
                t(3, 3, 'Sousse', 'Tunis', 'Gare de Sousse', 3, 140, 3, 'Départ à 6h45, arrivée prévue avant 9h au centre-ville.', 'accepter'),
                t(4, 3, 'Sousse', 'Monastir', 'Devant la faculté de médecine', 1, 22, 4, 'Trajet quotidien, départ à 8h.', 'accepter'),
                t(5, 4, 'Sfax', 'Tunis', 'Station-service route de Tunis', 4, 270, 2, 'Départ à 6h, une pause à El Jem.', 'accepter'),
                t(6, 4, 'Sfax', 'Gabès', 'Bab Bhar', 8, 137, 3, 'Départ à 9h, retour le lendemain.', 'en attente'),
                t(7, 5, 'Nabeul', 'Tunis', 'Gare de Nabeul', 2, 67, 3, 'Départ à 7h15, dépose possible place Barcelone.', 'accepter'),
                t(8, 5, 'Hammamet', 'Kairouan', 'Parking de la médina de Yasmine', 6, 95, 3, 'Départ à 10h. Voiture climatisée, non-fumeur.', 'accepter'),
                t(9, 2, 'Tunis', 'Tabarka', 'Gare routière Bab Saadoun', 10, 175, 3, 'Week-end à Tabarka, départ à 16h.', 'en attente'),
                t(10, 3, 'Monastir', 'Mahdia', 'Marina de Monastir', -4, 45, 2, 'Départ à 18h.', 'accepter'),
                t(11, 4, 'Sfax', 'Djerba', 'Bab Bhar', 12, 230, 3, 'Traversée par le bac de Jorf, départ à 8h.', 'accepter'),
                t(12, 5, 'Nabeul', 'Sousse', 'Gare de Nabeul', 7, 100, 3, 'Départ à 8h par Hammamet et l\'autoroute.', 'annuler'),
                t(13, 6, 'Bizerte', 'Tunis', 'Vieux port de Bizerte', -10, 65, 3, 'Départ à 7h.', 'accepter')
            ],
            reservations: [
                r(1, 1, 8, 24, 'Bonjour, je serai au rendez-vous à 7h20.', 'acceptee'),
                r(2, 3, 9, 5, 'Est-il possible de me déposer à Tunis Marine ?', 'en attente'),
                r(3, 5, 10, 2, '', 'en attente'),
                r(4, 1, 11, 3, 'J\'ai une petite valise.', 'en attente'),
                r(5, 8, 12, 48, '', 'acceptee'),
                r(6, 2, 8, 72, 'Je peux partir plus tôt si besoin.', 'refusee'),
                r(7, 10, 9, 144, '', 'acceptee')
            ]
        };
    }

    /* ================================================================
     * État de la page : données, session, message flash
     * ================================================================ */

    var D, S, F, moi = null;
    var page = document.body.getAttribute('data-page') || 'index';
    var params = lireParametres();

    function charger() {
        nettoyerAnciennesVersions();
        D = lire(CLE_DONNEES);
        if (!D || D.version !== VERSION || !D.creeLe || D.creeLe < jour(-JOURS_CONSERVATION)) {
            D = graine();
            ecrire(CLE_DONNEES, D);
            effacer(CLE_SESSION);
        }
        S = lire(CLE_SESSION) || {};
        F = lire(CLE_FLASH) || {};
        effacer(CLE_FLASH);
    }

    function sauver() {
        ecrire(CLE_DONNEES, D);
    }

    function flash(type, message) {
        var f = {};
        f[type] = message;
        ecrire(CLE_FLASH, f);
    }

    function aller(url) {
        window.location.href = url;
    }

    function lireParametres() {
        var res = {}, q = window.location.search.replace(/^\?/, '');
        if (!q) {
            return res;
        }
        $.each(q.split('&'), function (i, paire) {
            var p = paire.split('=');
            try {
                res[decodeURIComponent(p[0])] = decodeURIComponent((p[1] || '').replace(/\+/g, ' '));
            } catch (err) {
                // paramètre mal encodé : ignoré
            }
        });
        return res;
    }

    /* ================================================================
     * Outils
     * ================================================================ */

    function e(s) {
        return String(s === null || s === undefined ? '' : s).replace(/[&<>"']/g, function (c) {
            return { '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&#34;', '\'': '&#39;' }[c];
        });
    }

    function trouver(liste, id) {
        id = parseInt(id, 10);
        for (var i = 0; i < liste.length; i++) {
            if (liste[i].id === id) {
                return liste[i];
            }
        }
        return null;
    }

    function filtrer(liste, test) {
        var res = [];
        for (var i = 0; i < liste.length; i++) {
            if (test(liste[i])) {
                res.push(liste[i]);
            }
        }
        return res;
    }

    function retirer(liste, test) {
        for (var i = liste.length - 1; i >= 0; i--) {
            if (test(liste[i])) {
                liste.splice(i, 1);
            }
        }
    }

    function trier(liste, cle, decroissant) {
        return liste.slice().sort(function (a, b) {
            var r = a[cle] < b[cle] ? -1 : (a[cle] > b[cle] ? 1 : a.id - b.id);
            return decroissant ? -r : r;
        });
    }

    function utilisateur(id) {
        return trouver(D.utilisateurs, id);
    }

    function trajet(id) {
        return trouver(D.trajets, id);
    }

    function reservation(id) {
        return trouver(D.reservations, id);
    }

    function comptes(role) {
        return trier(filtrer(D.utilisateurs, function (x) { return x.role === role; }), 'id', true);
    }

    function nomComplet(x) {
        return x ? x.prenom + ' ' + x.nom : '';
    }

    function initiales(x) {
        return x ? (x.prenom || '').charAt(0) + (x.nom || '').charAt(0) : '';
    }

    function cin8(n) {
        var s = String(n || '');
        while (s.length < 8) {
            s = '0' + s;
        }
        return s;
    }

    function sansAccents(s) {
        s = String(s || '').toLowerCase();
        return s.normalize ? s.normalize('NFD').replace(/[̀-ͯ]/g, '') : s;
    }

    function loginPris(role, login, saufId) {
        login = $.trim(login || '').toLowerCase();
        return filtrer(D.utilisateurs, function (x) {
            return x.role === role && x.id !== saufId && x.login.toLowerCase() === login;
        }).length > 0;
    }

    var ESPACES = {
        admin: { connexion: 'login.html', accueil: 'Accueil.html' },
        conducteur: { connexion: 'loginC.html', accueil: 'AccueilC.html', inscription: 'Sinscrire.html' },
        voyageur: { connexion: 'loginV.html', accueil: 'AccueilV.html', inscription: 'SinscrireV.html' }
    };

    function connecte(role) {
        var x = S[role] ? utilisateur(S[role]) : null;
        return x && x.role === role ? x : null;
    }

    var VILLES = ['Tunis', 'Ariana', 'Ben Arous', 'La Marsa', 'Bizerte', 'Béja', 'Jendouba', 'Tabarka',
        'Le Kef', 'Zaghouan', 'Nabeul', 'Hammamet', 'Kélibia', 'Sousse', 'Monastir', 'Mahdia',
        'Kairouan', 'Sfax', 'Gabès', 'Médenine', 'Djerba', 'Zarzis', 'Tataouine', 'Gafsa',
        'Tozeur', 'Kasserine', 'Sidi Bouzid', 'Kébili'];

    function listeVilles() {
        return '<datalist id="villes">' + $.map(VILLES, function (v) {
            return '<option value="' + e(v) + '">';
        }).join('') + '</datalist>';
    }

    /* ================================================================
     * Morceaux d'interface (équivalents des fichiers inc/*.jspf)
     * ================================================================ */

    var BOUTON_MENU = '<span class="sr-only">Afficher le menu</span><span class="icon-bar"></span><span class="icon-bar"></span><span class="icon-bar"></span>';
    var LOGO = '<img src="resources/img/logo-covoit.svg" alt="">';
    var PIED = '<footer><div class="container">Covoiturage · prototype scolaire (Spring MVC, JSP, Bootstrap 3) · <a href="index.html">Page d\'accueil</a></div></footer>';

    function alerte(type, message) {
        var ok = type === 'succes';
        return '<div class="alert alert-' + (ok ? 'success' : 'danger') + ' alert-dismissible" role="alert">' +
            '<button type="button" class="close" data-dismiss="alert" aria-label="Fermer"><span aria-hidden="true">&times;</span></button>' +
            '<i class="fa ' + (ok ? 'fa-check-circle' : 'fa-exclamation-triangle') + '"></i>' + e(message) + '</div>';
    }

    function zoneAlertes() {
        return '<div class="zone-alertes">' + (F.succes ? alerte('succes', F.succes) : '') +
            (F.erreur ? alerte('erreur', F.erreur) : '') + '</div>';
    }

    function afficherAlerte(type, message) {
        var $z = $('.zone-alertes').first();
        $z.html(alerte(type, message));
        if ($z.offset().top < $(window).scrollTop() + 60) {
            $('html, body').scrollTop(Math.max(0, $z.offset().top - 80));
        }
    }

    /* Erreurs « renvoyées par le serveur » : mêmes états Bootstrap que la validation de covoit.js. */
    function afficherErreurs(erreurs, $f) {
        var champs = $.map(erreurs, function (message, champ) { return champ; });
        if (!champs.length) {
            return false;
        }
        $.each(erreurs, function (champ, message) {
            window.Covoit.afficherErreur($f.find('[name="' + champ + '"]'), message);
        });
        afficherAlerte('erreur', 'Le formulaire contient des erreurs : corrigez les champs indiqués en rouge.');
        $f.find('.has-error :input').first().focus();
        return true;
    }

    function layoutAdmin(titre, menu, contenu) {
        var ini = e(moi.login.substring(0, 2).toUpperCase());
        function item(cle, lien, icone, libelle) {
            return '<li' + (menu === cle ? ' class="selected"' : '') + '><a href="' + lien + '"><i class="fa ' + icone + ' fa-fw"></i> ' + libelle + '</a></li>';
        }
        var deconnexion = '<a href="#" data-action="deconnexion" data-role="admin"><i class="fa fa-sign-out fa-fw"></i> Déconnexion</a>';
        return '<div id="wrapper">' +
            '<nav class="navbar navbar-default navbar-fixed-top covoit-navbar" role="navigation" id="navbar">' +
            '<div class="navbar-header">' +
            '<button type="button" class="navbar-toggle" data-toggle="collapse" data-target=".sidebar-collapse">' + BOUTON_MENU + '</button>' +
            '<a class="navbar-brand covoit-brand" href="Accueil.html">' + LOGO + ' Covoiturage <small class="hidden-xs">Administration</small></a>' +
            '</div>' +
            '<ul class="nav navbar-top-links navbar-right hidden-xs hidden-sm"><li class="dropdown">' +
            '<a class="dropdown-toggle" data-toggle="dropdown" href="#" role="button" aria-haspopup="true" aria-expanded="false">' +
            '<span class="avatar avatar-sm avatar-orange">' + ini + '</span>' + e(moi.login) + ' <span class="caret"></span></a>' +
            '<ul class="dropdown-menu dropdown-user">' +
            '<li><a href="modifierProfilea.html"><i class="fa fa-user fa-fw"></i> Mon profil</a></li>' +
            '<li class="divider"></li><li>' + deconnexion + '</li></ul>' +
            '</li></ul>' +
            '</nav>' +
            '<nav class="navbar-default navbar-static-side" role="navigation"><div class="sidebar-collapse collapse"><ul class="nav" id="side-menu">' +
            '<li><div class="carte-admin clearfix"><span class="avatar avatar-orange">' + ini + '</span><strong>' + e(moi.login) + '</strong><span class="role">Administrateur</span></div></li>' +
            item('accueil', 'Accueil.html', 'fa-dashboard', 'Tableau de bord') +
            item('conducteurs', 'CompteConducteur.html', 'fa-car', 'Comptes conducteurs') +
            item('voyageurs', 'CompteVoyageur.html', 'fa-users', 'Comptes voyageurs') +
            item('trajets', 'trajetsPublier.html', 'fa-road', 'Trajets publiés') +
            item('profil', 'modifierProfilea.html', 'fa-user', 'Mon profil') +
            '<li>' + deconnexion + '</li>' +
            '</ul></div></nav>' +
            '<div id="page-wrapper">' +
            '<div class="row"><div class="col-lg-12"><h1 class="page-header">' + e(titre) + '</h1></div></div>' +
            zoneAlertes() + contenu +
            '</div></div>';
    }

    function layoutMembre(espace, titre, menu, contenu) {
        var cond = espace === 'conducteur';
        var deco = ' href="#" data-action="deconnexion" data-role="' + espace + '"';
        function item(cle, lien, icone, libelle) {
            return '<li><a' + (menu === cle ? ' class="menu-top-active"' : '') + ' href="' + lien + '"><i class="fa ' + icone + '"></i> ' + libelle + '</a></li>';
        }
        var items = cond ?
            item('accueil', 'AccueilC.html', 'fa-home', 'Accueil') +
            item('trajets', 'Gtrajet.html', 'fa-road', 'Mes trajets') +
            item('publier', 'ajouterTr.html', 'fa-plus-circle', 'Publier un trajet') +
            item('demandes', 'Gdemande.html', 'fa-inbox', 'Demandes de réservation') +
            item('profil', 'modifierProfilC.html', 'fa-user', 'Mon profil') :
            item('recherche', 'AccueilV.html', 'fa-search', 'Rechercher un trajet') +
            item('reservations', 'mesReservations.html', 'fa-ticket', 'Mes réservations');
        return '<div class="navbar navbar-inverse set-radius-zero covoit-navbar"><div class="container">' +
            '<div class="navbar-header">' +
            '<button type="button" class="navbar-toggle" data-toggle="collapse" data-target=".menu-membre">' + BOUTON_MENU + '</button>' +
            '<a class="navbar-brand covoit-brand" href="' + ESPACES[espace].accueil + '">' + LOGO + ' Covoiturage <small class="hidden-xs">Espace ' + espace + '</small></a>' +
            '</div>' +
            '<div class="navbar-utilisateur hidden-xs">' +
            '<span class="avatar avatar-sm' + (cond ? '' : ' avatar-bleu') + '">' + e(initiales(moi)) + '</span>' + e(nomComplet(moi)) +
            ' <a class="btn btn-sombre btn-sm"' + deco + '><i class="fa fa-sign-out"></i> Déconnexion</a>' +
            '</div>' +
            '</div></div>' +
            '<section class="menu-section"><div class="container"><div class="navbar-collapse collapse menu-membre">' +
            '<ul id="menu-top" class="nav navbar-nav">' + items +
            '<li class="visible-xs"><a' + deco + '><i class="fa fa-sign-out"></i> Déconnexion (' + e(moi.prenom) + ')</a></li>' +
            '</ul></div></div></section>' +
            '<div class="content-wrapper"><div class="container">' +
            '<h1 class="page-head-line">' + e(titre) + '</h1>' +
            zoneAlertes() + contenu +
            '</div></div>' + PIED;
    }

    function layoutPublic(contenu) {
        return '<div class="navbar navbar-inverse set-radius-zero covoit-navbar navbar-public"><div class="container">' +
            '<div class="navbar-header"><a class="navbar-brand covoit-brand" href="index.html">' + LOGO + ' Covoiturage</a></div>' +
            '<div class="navbar-utilisateur"><a class="btn btn-sombre btn-sm" href="index.html"><i class="fa fa-home"></i> Accueil</a></div>' +
            '</div></div>' +
            '<div class="content-wrapper page-connexion"><div class="container">' + contenu + '</div></div>' + PIED;
    }

    function avatar(x, classe) {
        return '<span class="avatar avatar-sm' + (classe ? ' ' + classe : '') + '">' + e(initiales(x)) + '</span>';
    }

    function route(t) {
        return e(t.depart) + ' <i class="fa fa-long-arrow-right"></i> ' + e(t.arrivee);
    }

    function celluleDate(iso, classe) {
        return '<td class="date-cellule' + (classe ? ' ' + classe : '') + '"><span class="hidden">' + iso + '</span>' + dateFr(iso) + '</td>';
    }

    function etiquetteTrajet(t) {
        if (t.etat === 'accepter') {
            return '<span class="label label-success">Validé</span>';
        }
        if (t.etat === 'annuler') {
            return '<span class="label label-danger">Annulé</span>';
        }
        return '<span class="label label-warning">En attente</span>';
    }

    function etiquetteCompte(x) {
        if (x.etat === 'valider') {
            return '<span class="hidden">2</span><span class="label label-success">Validé</span>';
        }
        if (x.etat === 'desactiver') {
            return '<span class="hidden">3</span><span class="label label-default">Désactivé</span>';
        }
        return '<span class="hidden">1</span><span class="label label-warning">En attente</span>';
    }

    function etiquetteReservation(r) {
        if (r.etat === 'acceptee') {
            return '<span class="hidden">2</span><span class="label label-success">Acceptée</span>';
        }
        if (r.etat === 'refusee') {
            return '<span class="hidden">3</span><span class="label label-danger">Refusée</span>';
        }
        return '<span class="hidden">1</span><span class="label label-warning">En attente</span>';
    }

    /* Colonnes secondaires des tableaux (classes Bootstrap 3, comme dans les JSP) */
    var GRAND = 'hidden-xs hidden-sm hidden-md'; // visible à partir de 1200 px
    var MOYEN = 'hidden-xs hidden-sm';           // visible à partir de 992 px

    function td(contenu, classe) {
        return '<td' + (classe ? ' class="' + classe + '"' : '') + '>' + contenu + '</td>';
    }

    /* bouton d'action : libellé affiché sur grand écran, icône seule en dessous (voir .btn-libelle) */
    function bouton(classe, icone, libelle, attributs) {
        return '<a class="btn ' + classe + ' btn-xs" title="' + libelle + '" ' + attributs + '><i class="fa ' + icone + '"></i><span class="btn-libelle"> ' + libelle + '</span></a> ';
    }

    /* bouton icône seule (titre au survol, libellé lu par les lecteurs d'écran) */
    function boutonIcone(classe, icone, libelle, attributs) {
        return '<a class="btn ' + classe + ' btn-xs" title="' + libelle + '" ' + attributs + '><i class="fa ' + icone + '"></i><span class="sr-only">' + libelle + '</span></a> ';
    }

    function confirmation(message, libelle, classe) {
        return ' data-confirm="' + e(message) + '" data-confirm-bouton="' + e(libelle) + '"' +
            (classe ? ' data-confirm-classe="' + classe + '"' : '');
    }

    function panneau(icone, titre, nombre, corps) {
        return '<div class="panel panel-default"><div class="panel-heading"><i class="fa ' + icone + '"></i> ' + titre +
            (nombre === null ? '' : ' <span class="badge">' + nombre + '</span>') + '</div>' + corps + '</div>';
    }

    function etatVide(icone, texte, action) {
        return '<div class="etat-vide"><i class="fa ' + icone + '"></i><p>' + texte + '</p>' + (action || '') + '</div>';
    }

    function tableau(entetes, lignes, tri, sens) {
        return '<table class="table table-striped table-bordered table-hover js-datatable" data-tri-colonne="' + tri + '"' +
            (sens ? ' data-tri-sens="' + sens + '"' : '') + '><thead><tr>' +
            $.map(entetes, function (h) {
                if (h === 'Actions') {
                    return '<th class="no-sort">Actions</th>';
                }
                return $.isArray(h) ? '<th class="' + h[1] + '">' + h[0] + '</th>' : '<th>' + h + '</th>';
            }).join('') +
            '</tr></thead><tbody>' + lignes + '</tbody></table>';
    }

    function tuile(classe, icone, chiffre, libelle, pied, colonnes) {
        return '<div class="' + colonnes + '"><div class="tuile' + (classe ? ' ' + classe : '') + '">' +
            '<i class="fa ' + icone + '"></i><div class="tuile-chiffre">' + chiffre + '</div>' +
            '<div class="tuile-libelle">' + libelle + '</div>' + pied + '</div></div>';
    }

    function piedFormulaire(libelle, retour, libelleRetour) {
        return '<div class="formulaire-pied"><button type="submit" class="btn btn-primary"><i class="fa fa-check"></i> ' + libelle + '</button> ' +
            '<a class="btn btn-default" href="' + retour + '">' + (libelleRetour || 'Annuler') + '</a></div>';
    }

    /* Champs d'un compte : équivalent de inc/champs-utilisateur.jspf */
    function champsUtilisateur(x, inscription) {
        x = x || {};
        var ob = ' <span class="obligatoire">*</span>';
        function groupe(colonne, id, libelle, entree, aide) {
            var g = '<div class="form-group"><label class="control-label" for="' + id + '">' + libelle + '</label>' + entree +
                (aide ? '<span class="help-block">' + aide + '</span>' : '') + '</div>';
            return colonne ? '<div class="' + colonne + '">' + g + '</div>' : g;
        }
        return '<fieldset><legend>Identité</legend><div class="row">' +
            groupe('col-sm-6', 'prenom', 'Prénom' + ob, '<input type="text" class="form-control" id="prenom" name="prenom" value="' + e(x.prenom) + '" required maxlength="60" autocomplete="given-name" data-erreur="Le prénom est obligatoire.">') +
            groupe('col-sm-6', 'nom', 'Nom' + ob, '<input type="text" class="form-control" id="nom" name="nom" value="' + e(x.nom) + '" required maxlength="60" autocomplete="family-name" data-erreur="Le nom est obligatoire.">') +
            '</div><div class="row">' +
            groupe('col-sm-4', 'age', 'Âge' + ob, '<input type="number" class="form-control" id="age" name="age" value="' + (x.age > 0 ? x.age : '') + '" required min="18" max="99" data-erreur="L\'âge doit être compris entre 18 et 99 ans.">') +
            groupe('col-sm-4', 'cin', 'N° de CIN' + ob, '<input type="text" class="form-control" id="cin" name="cin" value="' + (x.cin > 0 ? cin8(x.cin) : '') + '" required pattern="[0-9]{8}" maxlength="8" inputmode="numeric" placeholder="8 chiffres" data-erreur="Le numéro de CIN doit contenir 8 chiffres.">') +
            groupe('col-sm-4', 'ville', 'Ville', '<input type="text" class="form-control" id="ville" name="ville" value="' + e(x.ville) + '" maxlength="60" placeholder="Ex. : Sousse">') +
            '</div>' +
            groupe('', 'adresse', 'Adresse', '<input type="text" class="form-control" id="adresse" name="adresse" value="' + e(x.adresse) + '" maxlength="200" autocomplete="street-address">') +
            '</fieldset>' +
            '<fieldset><legend>Compte</legend><div class="row">' +
            groupe('col-sm-6', 'mail', 'Adresse e-mail' + ob, '<input type="email" class="form-control" id="mail" name="mail" value="' + e(x.mail) + '" required maxlength="120" autocomplete="email" placeholder="prenom.nom@exemple.com" data-erreur="L\'adresse e-mail n\'est pas valide.">') +
            groupe('col-sm-6', 'login', 'Login' + ob, '<input type="text" class="form-control" id="login" name="login" value="' + e(x.login) + '" required pattern=".{3,}" maxlength="40" autocomplete="username" data-erreur="Le login doit contenir au moins 3 caractères.">') +
            '</div><div class="row">' +
            groupe('col-sm-6', 'password', inscription ? 'Mot de passe' + ob : 'Nouveau mot de passe',
                '<input type="password" class="form-control" id="password" name="password" value=""' + (inscription ? ' required' : '') + ' pattern=".{6,}" autocomplete="new-password" data-erreur="Le mot de passe doit contenir au moins 6 caractères.">',
                inscription ? '' : 'Laissez vide pour garder le mot de passe actuel.') +
            (inscription ? groupe('col-sm-6', 'confirmation', 'Confirmer le mot de passe' + ob,
                '<input type="password" class="form-control" id="confirmation" name="confirmation" value="" required autocomplete="new-password" data-egal-a="#password" data-erreur-requis="Confirmez votre mot de passe." data-erreur="Les deux mots de passe ne correspondent pas.">') : '') +
            '</div></fieldset>';
    }

    function verifierUtilisateur(v, mdpObligatoire) {
        var er = {};
        if (!$.trim(v.prenom || '')) {
            er.prenom = 'Le prénom est obligatoire.';
        }
        if (!$.trim(v.nom || '')) {
            er.nom = 'Le nom est obligatoire.';
        }
        var age = parseInt(v.age, 10);
        if (!/^\d+$/.test($.trim(v.age || '')) || age < 18 || age > 99) {
            er.age = 'L\'âge doit être compris entre 18 et 99 ans.';
        }
        if (!/^[0-9]{8}$/.test($.trim(v.cin || '')) || parseInt(v.cin, 10) < 1) {
            er.cin = 'Le numéro de CIN doit contenir 8 chiffres.';
        }
        if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test($.trim(v.mail || ''))) {
            er.mail = 'L\'adresse e-mail n\'est pas valide.';
        }
        if ($.trim(v.login || '').length < 3) {
            er.login = 'Le login doit contenir au moins 3 caractères.';
        }
        if ((mdpObligatoire || v.password) && (v.password || '').length < 6) {
            er.password = 'Le mot de passe doit contenir au moins 6 caractères.';
        }
        return er;
    }

    /* Le mot de passe n'est pas gardé : dans la démo, tout mot de passe est accepté. */
    function copierProfil(v, x) {
        x.prenom = $.trim(v.prenom);
        x.nom = $.trim(v.nom);
        x.age = parseInt(v.age, 10);
        x.cin = parseInt(v.cin, 10);
        x.ville = $.trim(v.ville || '');
        x.adresse = $.trim(v.adresse || '');
        x.mail = $.trim(v.mail);
        x.login = $.trim(v.login);
    }

    function verifierTrajet(v) {
        var er = {}, dep = $.trim(v.lieu_depart || ''), arr = $.trim(v.lieu_arrivee || '');
        if (!dep) {
            er.lieu_depart = 'La ville de départ est obligatoire.';
        }
        if (!arr) {
            er.lieu_arrivee = 'La ville d\'arrivée est obligatoire.';
        } else if (dep && dep.toLowerCase() === arr.toLowerCase()) {
            er.lieu_arrivee = 'La ville d\'arrivée doit être différente de la ville de départ.';
        }
        if (!isoValide(v.date_depart)) {
            er.date_depart = 'La date de départ est obligatoire.';
        } else if (v.date_depart < jour(0)) {
            er.date_depart = 'La date de départ ne peut pas être dans le passé.';
        }
        if (!isoValide(v.date_arrivee)) {
            er.date_arrivee = 'La date d\'arrivée est obligatoire.';
        } else if (isoValide(v.date_depart) && v.date_arrivee < v.date_depart) {
            er.date_arrivee = 'La date d\'arrivée doit être après la date de départ.';
        }
        var distance = parseInt(v.distance, 10);
        if (!/^\d+$/.test($.trim(v.distance || '')) || distance < 1 || distance > 2000) {
            er.distance = 'La distance doit être comprise entre 1 et 2000 km.';
        }
        var places = parseInt(v.nb_places, 10);
        if (!/^\d+$/.test($.trim(v.nb_places || '')) || places < 1 || places > 8) {
            er.nb_places = 'Le nombre de places doit être compris entre 1 et 8.';
        }
        if ((v.desc_trajet || '').length > 255) {
            er.desc_trajet = 'La description ne doit pas dépasser 255 caractères.';
        }
        return er;
    }

    /* ================================================================
     * Pages publiques : connexion et inscription
     * ================================================================ */

    var ORDRE_ETAT = { valider: 1, nouveau: 2, desactiver: 3 };

    function pageConnexion(role) {
        var titres = { admin: 'Connexion administrateur', conducteur: 'Espace conducteur', voyageur: 'Espace voyageur' };
        var bas = {
            admin: '<a href="index.html"><i class="fa fa-arrow-left"></i> Retour à l\'accueil</a>',
            conducteur: 'Pas encore de compte ? <a href="Sinscrire.html">Inscrivez-vous comme conducteur</a>',
            voyageur: 'Pas encore de compte ? <a href="SinscrireV.html">Inscrivez-vous comme voyageur</a>'
        };
        var liste = filtrer(D.utilisateurs, function (x) { return x.role === role; }).sort(function (a, b) {
            return (ORDRE_ETAT[a.etat] || 9) - (ORDRE_ETAT[b.etat] || 9) || a.id - b.id;
        });
        var defaut = liste.length && liste[0].etat === 'valider' ? liste[0] : null;
        var etats = { valider: 'label-success">Validé', nouveau: 'label-warning">En attente', desactiver: 'label-default">Désactivé' };

        var comptesDemo = '<div class="panel panel-default comptes-demo">' +
            '<div class="panel-heading"><i class="fa fa-users"></i> ' + (role === 'admin' ? 'Compte de démonstration (fictif)' : 'Comptes de démonstration (fictifs)') + '</div>' +
            '<div class="list-group">' +
            $.map(liste, function (x) {
                var actif = defaut && x.id === defaut.id;
                return '<a href="#" class="list-group-item' + (actif ? ' active' : '') + (x.etat === 'valider' ? '' : ' desactive') + '" data-login="' + e(x.login) + '">' +
                    (role === 'admin' ? '' : '<span class="label ' + (etats[x.etat] || etats.nouveau) + '</span>') +
                    '<strong>' + e(role === 'admin' ? 'Administrateur' : nomComplet(x)) + '</strong> <span class="text-muted">' + e(x.login) + '</span></a>';
            }).join('') +
            '</div>' +
            '<div class="panel-footer text-muted">Cliquez sur un compte pour remplir le formulaire. N\'importe quel mot de passe est accepté' +
            (role === 'admin' ? '.' : ' ; un compte « En attente » doit d\'abord être validé par l\'administrateur.') + '</div>' +
            '</div>';

        return layoutPublic(
            '<div class="panel panel-default panel-connexion">' +
            '<div class="panel-heading">' + LOGO + '<h1>' + titres[role] + '</h1></div>' +
            '<div class="panel-body">' + zoneAlertes() +
            '<form method="post" class="js-valider" data-formulaire="connexion" data-role="' + role + '">' +
            '<div class="form-group"><label class="control-label" for="login">Login</label>' +
            '<input class="form-control" id="login" name="login" type="text" value="' + e(defaut ? defaut.login : '') + '" required autocomplete="username" data-erreur="Saisissez votre login."></div>' +
            '<div class="form-group"><label class="control-label" for="password">Mot de passe</label>' +
            '<input class="form-control" id="password" name="password" type="password" value="' + (defaut ? 'demo123' : '') + '" required autocomplete="current-password" data-erreur="Saisissez votre mot de passe."></div>' +
            '<button type="submit" class="btn btn-primary btn-lg btn-block"><i class="fa fa-sign-in"></i> Se connecter</button>' +
            '</form>' +
            '<p class="lien-bas">' + bas[role] + '</p>' +
            '</div></div>' + comptesDemo);
    }

    function pageInscription(role) {
        var titre = role === 'voyageur' ? 'Inscription voyageur' : 'Inscription conducteur';
        return layoutPublic(
            '<div class="row"><div class="col-md-10 col-md-offset-1 col-lg-8 col-lg-offset-2">' +
            '<h1 class="page-head-line">' + titre + '</h1>' +
            '<div class="panel panel-default"><div class="panel-heading"><i class="fa fa-user-plus"></i> Créer un compte ' + role + '</div>' +
            '<div class="panel-body">' +
            '<p class="text-muted">Votre compte sera actif dès que l\'administrateur l\'aura validé. Les champs marqués d\'un <span class="obligatoire text-danger">*</span> sont obligatoires.</p>' +
            zoneAlertes() +
            '<form method="post" class="js-valider" data-formulaire="inscription" data-role="' + role + '">' +
            champsUtilisateur({}, true) +
            piedFormulaire('Créer mon compte', ESPACES[role].connexion, 'J\'ai déjà un compte') +
            '</form></div></div></div></div>');
    }

    /* ================================================================
     * Espace administrateur
     * ================================================================ */

    function pageAccueilAdmin() {
        var cond = comptes('conducteur'), voy = comptes('voyageur');
        var trajets = trier(D.trajets, 'dateDepart', true);
        var aValider = filtrer(trajets, function (t) { return t.etat !== 'accepter' && t.etat !== 'annuler'; });
        var valides = filtrer(trajets, function (t) { return t.etat === 'accepter'; }).length;
        var annules = filtrer(trajets, function (t) { return t.etat === 'annuler'; }).length;
        function nouveau(x) { return x.etat === 'nouveau'; }
        var condAttente = filtrer(cond, nouveau).length, voyAttente = filtrer(voy, nouveau).length;
        var resAttente = filtrer(D.reservations, function (r) { return r.etat === 'en attente'; }).length;

        var h = '<p class="page-sous-titre">Bienvenue, ' + e(moi.login) + '. Voici les chiffres de la plateforme.</p>';
        h += '<div class="row">' +
            tuile('', 'fa-car', cond.length, 'Conducteurs', '<a href="CompteConducteur.html">Gérer les comptes <i class="fa fa-arrow-right"></i></a>', 'col-sm-6 col-lg-3') +
            tuile('tuile-bleu', 'fa-users', voy.length, 'Voyageurs', '<a href="CompteVoyageur.html">Gérer les comptes <i class="fa fa-arrow-right"></i></a>', 'col-sm-6 col-lg-3') +
            tuile('tuile-orange', 'fa-road', trajets.length, 'Trajets publiés', '<a href="trajetsPublier.html">Voir les trajets <i class="fa fa-arrow-right"></i></a>', 'col-sm-6 col-lg-3') +
            tuile('tuile-nuit', 'fa-ticket', D.reservations.length, 'Réservations', '<span class="text-muted small">' +
                (resAttente ? 'dont ' + resAttente + ' en attente de réponse' : 'Toutes ont reçu une réponse') + '</span>', 'col-sm-6 col-lg-3') +
            '</div>';

        var corps;
        if (!aValider.length) {
            corps = '<div class="etat-vide"><i class="fa fa-check-circle"></i>Aucun trajet en attente de validation.</div>';
        } else {
            corps = '<div class="table-responsive"><table class="table table-hover"><thead><tr><th>Trajet</th><th>Départ</th><th>Actions</th></tr></thead><tbody>' +
                $.map(aValider, function (t) {
                    return '<tr><td class="trajet-ligne">' + route(t) + '<small class="trajet-par">par ' + e(nomComplet(utilisateur(t.conducteur))) + '</small></td>' +
                        '<td class="date-cellule">' + dateFr(t.dateDepart) + '</td><td class="actions">' +
                        bouton('btn-success', 'fa-check', 'Valider', 'href="#" data-action="validerTrajet" data-id="' + t.id + '" data-retour="accueil"') +
                        bouton('btn-danger', 'fa-ban', 'Annuler', 'href="#" data-action="annulerTrajet" data-id="' + t.id + '" data-retour="accueil"' +
                            confirmation('Annuler ce trajet ? Il ne sera pas proposé aux voyageurs.', 'Annuler le trajet')) +
                        '</td></tr>';
                }).join('') + '</tbody></table></div>';
        }

        h += '<div class="row"><div class="col-lg-7">' +
            panneau('fa-clock-o', 'Trajets à valider', aValider.length, corps) +
            '</div><div class="col-lg-5">' +
            panneau('fa-user-plus', 'Inscriptions à valider', null,
                '<div class="list-group liste-a-traiter">' +
                '<a class="list-group-item" href="CompteConducteur.html"><span class="badge">' + condAttente + '</span><i class="fa fa-car fa-fw"></i> Conducteurs</a>' +
                '<a class="list-group-item" href="CompteVoyageur.html"><span class="badge">' + voyAttente + '</span><i class="fa fa-users fa-fw"></i> Voyageurs</a>' +
                '</div>') +
            panneau('fa-pie-chart', 'Trajets par statut', null,
                '<div class="panel-body">' +
                '<div id="graphe-trajets" data-valides="' + valides + '" data-attente="' + aValider.length + '" data-annules="' + annules + '"></div>' +
                '<ul class="legende-graphe">' +
                '<li><i style="background-color:#16a085"></i>Validés (' + valides + ')</li>' +
                '<li><i style="background-color:#e67e22"></i>En attente (' + aValider.length + ')</li>' +
                '<li><i style="background-color:#c0392b"></i>Annulés (' + annules + ')</li>' +
                '</ul></div>') +
            '</div></div>';
        return layoutAdmin('Tableau de bord', 'accueil', h);
    }

    function pageComptes(role) {
        var liste = comptes(role), cond = role === 'conducteur';
        var icone = cond ? 'fa-car' : 'fa-users';
        var corps;
        if (!liste.length) {
            corps = etatVide(icone, 'Aucun ' + role + ' inscrit pour le moment.');
        } else {
            corps = tableau([cond ? 'Conducteur' : 'Voyageur', ['Âge', GRAND], ['CIN', GRAND], 'Ville', ['E-mail', GRAND], 'Statut', 'Actions'],
                $.map(liste, function (x) {
                    var nom = nomComplet(x), id = ' data-id="' + x.id + '"';
                    var actions = '';
                    if (x.etat !== 'valider') {
                        actions += bouton('btn-success', 'fa-check', x.etat === 'desactiver' ? 'Réactiver' : 'Valider', 'href="#" data-action="validerCompte"' + id);
                    }
                    actions += boutonIcone('btn-default', 'fa-pencil', 'Modifier', 'href="' + (cond ? 'modifierCond' : 'modifierVoy') + '.html?id=' + x.id + '"');
                    if (x.etat === 'valider') {
                        actions += boutonIcone('btn-warning', 'fa-ban', 'Désactiver', 'href="#" data-action="desactiverCompte"' + id +
                            confirmation('Désactiver le compte ' + role + ' ' + nom + ' ? La connexion sera bloquée' +
                                (cond ? ' et ses trajets ne seront plus proposés' : '') + '. Vous pourrez réactiver le compte.', 'Désactiver', 'btn-warning'));
                    }
                    actions += boutonIcone('btn-danger', 'fa-trash-o', 'Supprimer', 'href="#" data-action="supprimerCompte"' + id +
                        confirmation('Supprimer définitivement le compte ' + role + ' ' + nom + ' ? ' +
                            (cond ? 'Ses trajets et les réservations associées seront aussi supprimés.' :
                                'Ses réservations seront annulées et les places rendues aux conducteurs.'), 'Supprimer'));
                    return '<tr><td class="cellule-personne">' + avatar(x, cond ? '' : 'avatar-bleu') +
                        '<span class="personne-texte"><strong>' + e(nom) + '</strong><small>' + e(x.login) + '</small></span></td>' +
                        td(x.age, GRAND) + td(cin8(x.cin), GRAND) + td(e(x.ville)) + td(e(x.mail), GRAND) +
                        '<td>' + etiquetteCompte(x) + '</td><td class="actions">' + actions + '</td></tr>';
                }).join(''), 5);
        }
        return layoutAdmin(cond ? 'Comptes conducteurs' : 'Comptes voyageurs', cond ? 'conducteurs' : 'voyageurs',
            '<p class="page-sous-titre">Validez les nouvelles inscriptions, modifiez ou désactivez un compte.</p>' +
            panneau(icone, (cond ? 'Conducteurs' : 'Voyageurs') + ' inscrits', liste.length, '<div class="panel-body">' + corps + '</div>'));
    }

    function pageModifierCompte(role) {
        var cond = role === 'conducteur', retour = cond ? 'CompteConducteur.html' : 'CompteVoyageur.html';
        var x = utilisateur(params.id);
        if (!x || x.role !== role) {
            window.location.replace(retour);
            return null;
        }
        return layoutAdmin(cond ? 'Modifier un conducteur' : 'Modifier un voyageur', cond ? 'conducteurs' : 'voyageurs',
            '<div class="row"><div class="col-lg-9">' +
            panneau('fa-pencil', 'Compte ' + role + ' : ' + e(nomComplet(x)), null,
                '<div class="panel-body"><form method="post" class="js-valider" data-formulaire="modifierCompte" data-id="' + x.id + '">' +
                champsUtilisateur(x, false) + piedFormulaire('Enregistrer', retour) + '</form></div>') +
            '</div></div>');
    }

    function pageTrajetsAdmin() {
        var liste = trier(D.trajets, 'dateDepart', true), corps;
        if (!liste.length) {
            corps = etatVide('fa-road', 'Aucun trajet publié pour le moment.');
        } else {
            corps = tableau(['Trajet', 'Conducteur', 'Départ', ['Rendez-vous', GRAND], ['Distance', GRAND], 'Places libres', 'Statut', 'Actions'],
                $.map(liste, function (t) {
                    var actions = '';
                    if (t.etat !== 'accepter') {
                        actions += bouton('btn-success', 'fa-check', 'Valider', 'href="#" data-action="validerTrajet" data-id="' + t.id + '"');
                    }
                    if (t.etat !== 'annuler') {
                        actions += bouton('btn-danger', 'fa-ban', 'Annuler', 'href="#" data-action="annulerTrajet" data-id="' + t.id + '"' +
                            confirmation('Annuler le trajet ' + t.titre + ' ? Il ne sera plus proposé aux voyageurs.', 'Annuler le trajet'));
                    }
                    var tri = t.etat === 'accepter' ? 2 : (t.etat === 'annuler' ? 3 : 1);
                    return '<tr><td class="trajet-ligne">' + route(t) + '</td><td>' + e(nomComplet(utilisateur(t.conducteur))) + '</td>' +
                        celluleDate(t.dateDepart) + td(e(t.lieu), GRAND) + td(t.distance + ' km', GRAND) + td(t.places) +
                        '<td><span class="hidden">' + tri + '</span>' + etiquetteTrajet(t) + '</td><td class="actions">' + actions + '</td></tr>';
                }).join(''), 6);
        }
        return layoutAdmin('Trajets publiés', 'trajets',
            '<p class="page-sous-titre">Un trajet n\'est proposé aux voyageurs qu\'après sa validation.</p>' +
            panneau('fa-road', 'Tous les trajets', liste.length, '<div class="panel-body">' + corps + '</div>'));
    }

    function pageProfilAdmin() {
        return layoutAdmin('Mon profil', 'profil',
            '<div class="row"><div class="col-md-8 col-lg-6">' +
            panneau('fa-user', 'Identifiants de connexion', null,
                '<div class="panel-body"><form method="post" class="js-valider" data-formulaire="profilAdmin">' +
                '<div class="form-group"><label class="control-label" for="login">Login <span class="obligatoire">*</span></label>' +
                '<input type="text" class="form-control" id="login" name="login" value="' + e(moi.login) + '" required pattern=".{3,}" maxlength="40" autocomplete="username" data-erreur="Le login doit contenir au moins 3 caractères."></div>' +
                '<div class="form-group"><label class="control-label" for="password">Nouveau mot de passe</label>' +
                '<input type="password" class="form-control" id="password" name="password" value="" pattern=".{6,}" autocomplete="new-password" data-erreur="Le mot de passe doit contenir au moins 6 caractères.">' +
                '<span class="help-block">Laissez vide pour garder le mot de passe actuel.</span></div>' +
                piedFormulaire('Enregistrer', 'Accueil.html') +
                '</form></div>') +
            '</div></div>');
    }

    /* ================================================================
     * Espace conducteur
     * ================================================================ */

    function mesTrajets() {
        return trier(filtrer(D.trajets, function (t) { return t.conducteur === moi.id; }), 'dateDepart', true);
    }

    function demandesRecues() {
        var ids = {};
        $.each(mesTrajets(), function (i, t) { ids[t.id] = true; });
        return trier(filtrer(D.reservations, function (r) { return ids[r.trajet]; }), 'date', true);
    }

    function pageAccueilConducteur() {
        var trajets = mesTrajets(), aujourdhui = jour(0);
        var aVenir = filtrer(trajets, function (t) { return t.dateDepart >= aujourdhui; }).length;
        var attente = filtrer(trajets, function (t) { return t.etat === 'en attente'; }).length;
        var demandes = filtrer(demandesRecues(), function (r) { return r.etat === 'en attente'; }).length;
        return layoutMembre('conducteur', 'Espace conducteur', 'accueil',
            '<p class="page-sous-titre">Bonjour ' + e(moi.prenom) + ', voici où en sont vos trajets.</p>' +
            '<div class="row">' +
            tuile('', 'fa-road', trajets.length, 'Trajets publiés', '<a href="Gtrajet.html">Mes trajets <i class="fa fa-arrow-right"></i></a>', 'col-sm-6 col-md-3') +
            tuile('tuile-bleu', 'fa-calendar', aVenir, 'Trajets à venir', '<a href="Gtrajet.html">Voir le détail <i class="fa fa-arrow-right"></i></a>', 'col-sm-6 col-md-3') +
            tuile('tuile-nuit', 'fa-clock-o', attente, 'En attente de validation', '<span class="text-muted small">Validation par l\'administrateur</span>', 'col-sm-6 col-md-3') +
            tuile('tuile-orange', 'fa-inbox', demandes, 'Demandes à traiter', '<a href="Gdemande.html">Répondre <i class="fa fa-arrow-right"></i></a>', 'col-sm-6 col-md-3') +
            '</div>' +
            panneau('fa-hand-o-right', 'Que voulez-vous faire ?', null,
                '<div class="panel-body"><div class="barre-actions">' +
                '<a class="btn btn-primary" href="ajouterTr.html"><i class="fa fa-plus-circle"></i> Publier un trajet</a> ' +
                '<a class="btn btn-default" href="Gtrajet.html"><i class="fa fa-road"></i> Gérer mes trajets</a> ' +
                '<a class="btn btn-default" href="Gdemande.html"><i class="fa fa-inbox"></i> Voir les demandes</a> ' +
                '<a class="btn btn-default" href="modifierProfilC.html"><i class="fa fa-user"></i> Modifier mon profil</a>' +
                '</div>' +
                '<p class="text-muted"><i class="fa fa-info-circle"></i> Un trajet publié est proposé aux voyageurs dès que l\'administrateur l\'a validé. Chaque réservation retient une place ; vous acceptez ou refusez la demande.</p>' +
                '</div>'));
    }

    function pageMesTrajets() {
        var liste = mesTrajets(), corps;
        var publier = '<a class="btn btn-primary" href="ajouterTr.html"><i class="fa fa-plus-circle"></i> ';
        if (!liste.length) {
            corps = etatVide('fa-road', 'Vous n\'avez publié aucun trajet pour le moment.', publier + 'Publier mon premier trajet</a>');
        } else {
            corps = tableau(['Trajet', 'Départ', ['Arrivée', MOYEN], ['Rendez-vous', MOYEN], ['Distance', MOYEN], 'Places libres', 'Statut', 'Actions'],
                $.map(liste, function (t) {
                    return '<tr><td class="trajet-ligne">' + route(t) + '</td>' + celluleDate(t.dateDepart) +
                        td(dateFr(t.dateArrivee), 'date-cellule ' + MOYEN) + td(e(t.lieu), MOYEN) + td(t.distance + ' km', MOYEN) +
                        '<td>' + t.places + '</td><td>' + etiquetteTrajet(t) + '</td><td class="actions">' +
                        bouton('btn-default', 'fa-pencil', 'Modifier', 'href="modifierTr.html?id=' + t.id + '"') +
                        bouton('btn-danger', 'fa-trash-o', 'Supprimer', 'href="#" data-action="supprimerTrajet" data-id="' + t.id + '"' +
                            confirmation('Supprimer le trajet ' + t.titre + ' ? Les réservations de ce trajet seront aussi supprimées.', 'Supprimer')) +
                        '</td></tr>';
                }).join(''), 1, 'desc');
        }
        return layoutMembre('conducteur', 'Mes trajets', 'trajets',
            '<div class="barre-actions">' + publier + 'Publier un trajet</a></div>' +
            panneau('fa-road', 'Trajets que j\'ai publiés', liste.length, '<div class="panel-body">' + corps + '</div>'));
    }

    function pageFormulaireTrajet() {
        var modif = page === 'modifierTr', t = { places: 3 }, aujourdhui = jour(0);
        if (modif) {
            t = trajet(params.id);
            if (!t || t.conducteur !== moi.id) {
                window.location.replace('Gtrajet.html');
                return null;
            }
        }
        var ob = ' <span class="obligatoire">*</span>';
        function groupe(id, libelle, entree) {
            return '<div class="form-group"><label class="control-label" for="' + id + '">' + libelle + '</label>' + entree + '</div>';
        }
        function col(contenu) {
            return '<div class="col-sm-6">' + contenu + '</div>';
        }
        var formulaire = '<form method="post" class="js-valider" data-formulaire="trajet" data-id="' + (modif ? t.id : 0) + '">' +
            '<div class="row">' +
            col(groupe('lieu_depart', 'Ville de départ' + ob, '<input type="text" class="form-control" id="lieu_depart" name="lieu_depart" list="villes" value="' + e(t.depart) + '" required maxlength="60" placeholder="Ex. : Tunis" data-erreur="La ville de départ est obligatoire.">')) +
            col(groupe('lieu_arrivee', 'Ville d\'arrivée' + ob, '<input type="text" class="form-control" id="lieu_arrivee" name="lieu_arrivee" list="villes" value="' + e(t.arrivee) + '" required maxlength="60" placeholder="Ex. : Sousse" data-different-de="#lieu_depart" data-erreur-requis="La ville d\'arrivée est obligatoire." data-erreur="La ville d\'arrivée doit être différente de la ville de départ.">')) +
            '</div><div class="row">' +
            col(groupe('date_depart', 'Date de départ' + ob, '<input type="date" class="form-control" id="date_depart" name="date_depart" value="' + (t.dateDepart || '') + '" min="' + aujourdhui + '" required data-erreur-requis="La date de départ est obligatoire." data-erreur="La date de départ ne peut pas être dans le passé.">')) +
            col(groupe('date_arrivee', 'Date d\'arrivée' + ob, '<input type="date" class="form-control" id="date_arrivee" name="date_arrivee" value="' + (t.dateArrivee || '') + '" min="' + aujourdhui + '" required data-apres="#date_depart" data-erreur-requis="La date d\'arrivée est obligatoire." data-erreur="La date d\'arrivée doit être après la date de départ.">')) +
            '</div><div class="row">' +
            col(groupe('distance', 'Distance' + ob, '<div class="input-group"><input type="number" class="form-control" id="distance" name="distance" value="' + (t.distance > 0 ? t.distance : '') + '" required min="1" max="2000" data-erreur="La distance doit être comprise entre 1 et 2000 km."><span class="input-group-addon">km</span></div>')) +
            col(groupe('nb_places', 'Places libres' + ob, '<input type="number" class="form-control" id="nb_places" name="nb_places" value="' + (t.places > 0 ? t.places : '') + '" required min="1" max="8" data-erreur="Le nombre de places doit être compris entre 1 et 8.">')) +
            '</div>' +
            groupe('lieu', 'Point de rendez-vous', '<input type="text" class="form-control" id="lieu" name="lieu" value="' + e(t.lieu) + '" maxlength="120" placeholder="Ex. : devant la gare">') +
            groupe('desc_trajet', 'Informations pour les voyageurs', '<textarea class="form-control" id="desc_trajet" name="desc_trajet" rows="3" maxlength="255" placeholder="Heure de départ, bagages, arrêts possibles…" data-erreur="La description ne doit pas dépasser 255 caractères.">' + e(t.desc) + '</textarea>') +
            piedFormulaire(modif ? 'Enregistrer' : 'Publier le trajet', 'Gtrajet.html') +
            '</form>' + listeVilles();
        return layoutMembre('conducteur', modif ? 'Modifier un trajet' : 'Publier un trajet', modif ? 'trajets' : 'publier',
            '<div class="row"><div class="col-md-8">' +
            panneau('fa-road', modif ? 'Informations du trajet' : 'Nouveau trajet', null, '<div class="panel-body">' + formulaire + '</div>') +
            '</div><div class="col-md-4">' +
            panneau('fa-info-circle', 'Bon à savoir', null,
                '<div class="panel-body"><ul class="list-unstyled">' +
                '<li><p><i class="fa fa-check text-vert"></i> Le trajet est proposé aux voyageurs après validation par l\'administrateur.</p></li>' +
                '<li><p><i class="fa fa-check text-vert"></i> Chaque réservation retient une place ; vous l\'acceptez ou la refusez dans « Demandes de réservation ».</p></li>' +
                '<li><p><i class="fa fa-check text-vert"></i> Si vous refusez une demande, la place redevient libre.</p></li>' +
                '</ul></div>') +
            '</div></div>');
    }

    function pageDemandes() {
        var liste = demandesRecues(), corps;
        if (!liste.length) {
            corps = etatVide('fa-inbox', 'Aucune demande de réservation pour le moment.');
        } else {
            corps = tableau(['Voyageur', 'Trajet', 'Départ', 'Demandée le', ['Message', MOYEN], 'Statut', 'Actions'],
                $.map(liste, function (r) {
                    var t = trajet(r.trajet), v = utilisateur(r.voyageur), nom = nomComplet(v), actions;
                    if (r.etat === 'en attente') {
                        actions = bouton('btn-success', 'fa-check', 'Accepter', 'href="#" data-action="accepterDemande" data-id="' + r.id + '"') +
                            bouton('btn-danger', 'fa-times', 'Refuser', 'href="#" data-action="refuserDemande" data-id="' + r.id + '"' +
                                confirmation('Refuser la demande de réservation (' + nom + ', ' + t.titre + ') ? La place sera de nouveau proposée aux voyageurs.', 'Refuser'));
                    } else {
                        actions = '<span class="text-muted">Réponse envoyée</span>';
                    }
                    return '<tr><td>' + avatar(v, 'avatar-bleu') + e(nom) + '</td><td class="trajet-ligne">' + route(t) + '</td>' +
                        celluleDate(t.dateDepart) +
                        '<td class="date-cellule"><span class="hidden">' + instantIso(r.date) + '</span>' + instantFr(r.date, true) + '</td>' +
                        td(r.message ? e(r.message) : '<span class="text-muted">—</span>', MOYEN) +
                        '<td>' + etiquetteReservation(r) + '</td><td class="actions">' + actions + '</td></tr>';
                }).join(''), 5);
        }
        return layoutMembre('conducteur', 'Demandes de réservation', 'demandes',
            '<p class="page-sous-titre">Acceptez ou refusez les demandes des voyageurs. Une demande refusée libère la place.</p>' +
            panneau('fa-inbox', 'Demandes reçues', liste.length, '<div class="panel-body">' + corps + '</div>'));
    }

    function pageProfilConducteur() {
        return layoutMembre('conducteur', 'Mon profil', 'profil',
            '<div class="row"><div class="col-md-9">' +
            panneau('fa-user', 'Mes informations', null,
                '<div class="panel-body"><form method="post" class="js-valider" data-formulaire="profilConducteur">' +
                champsUtilisateur(moi, false) + piedFormulaire('Enregistrer', 'AccueilC.html') + '</form></div>') +
            '</div></div>');
    }

    /* ================================================================
     * Espace voyageur
     * ================================================================ */

    function mesReservations() {
        return trier(filtrer(D.reservations, function (r) { return r.voyageur === moi.id; }), 'date', true);
    }

    function pageRecherche() {
        var depart = $.trim(params.depart || ''), arrivee = $.trim(params.arrivee || ''), date = $.trim(params.date || '');
        var aujourdhui = jour(0);
        var recherche = !!(depart || arrivee || date);
        if (date && !isoValide(date)) {
            F.erreur = 'La date saisie n\'est pas valide : elle n\'a pas été prise en compte.';
            date = '';
        }
        var dep = sansAccents(depart), arr = sansAccents(arrivee);
        var liste = trier(filtrer(D.trajets, function (t) {
            var c = utilisateur(t.conducteur);
            return t.etat === 'accepter' && c && c.etat === 'valider' && t.places > 0 && t.dateDepart >= aujourdhui &&
                (!dep || sansAccents(t.depart).indexOf(dep) >= 0) &&
                (!arr || sansAccents(t.arrivee).indexOf(arr) >= 0) &&
                (!date || t.dateDepart === date);
        }), 'dateDepart', false);
        var dejaReserves = {};
        $.each(mesReservations(), function (i, r) {
            if (r.etat !== 'refusee') { // après un refus, le voyageur peut refaire une demande
                dejaReserves[r.trajet] = true;
            }
        });

        var h = '<p class="page-sous-titre">Bonjour ' + e(moi.prenom) + ', où allez-vous ?</p>' +
            '<div class="panel panel-default panel-recherche"><div class="panel-body">' +
            '<form action="AccueilV.html" method="get"><div class="row">' +
            '<div class="col-sm-6 col-md-4"><div class="form-group"><label class="control-label" for="depart">Départ</label>' +
            '<input type="text" class="form-control" id="depart" name="depart" list="villes" value="' + e(depart) + '" placeholder="Toutes les villes"></div></div>' +
            '<div class="col-sm-6 col-md-4"><div class="form-group"><label class="control-label" for="arrivee">Arrivée</label>' +
            '<input type="text" class="form-control" id="arrivee" name="arrivee" list="villes" value="' + e(arrivee) + '" placeholder="Toutes les villes"></div></div>' +
            '<div class="col-sm-6 col-md-2"><div class="form-group"><label class="control-label" for="date">Date</label>' +
            '<input type="date" class="form-control" id="date" name="date" value="' + e(date) + '" min="' + aujourdhui + '"></div></div>' +
            '<div class="col-sm-6 col-md-2"><div class="form-group"><label class="control-label hidden-xs">&nbsp;</label>' +
            '<button type="submit" class="btn btn-primary btn-block"><i class="fa fa-search"></i> Rechercher</button></div></div>' +
            '</div></form>' + listeVilles() + '</div></div>';

        h += '<h4>' + (liste.length === 0 ? 'Aucun trajet trouvé' : (liste.length === 1 ? '1 trajet disponible' : liste.length + ' trajets disponibles')) +
            (recherche ? ' <small><a href="AccueilV.html"><i class="fa fa-times"></i> Effacer la recherche</a></small>' : '') + '</h4>';

        if (!liste.length) {
            h += '<div class="panel panel-default">' +
                etatVide('fa-road', recherche ? 'Aucun trajet ne correspond à votre recherche. Essayez une autre date ou une autre ville.' : 'Aucun trajet à venir pour le moment.',
                    recherche ? '<a class="btn btn-default" href="AccueilV.html">Voir tous les trajets</a>' : '') + '</div>';
        } else {
            h += $.map(liste, function (t) {
                var c = utilisateur(t.conducteur), action;
                if (dejaReserves[t.id]) {
                    action = '<span class="label label-info">Déjà réservé</span><p><a href="mesReservations.html">Voir mes réservations</a></p>';
                } else {
                    action = '<button type="button" class="btn btn-primary" data-toggle="modal" data-target="#modal-reservation" data-id="' + t.id + '"' +
                        ' data-route="' + e(t.depart + ' → ' + t.arrivee) + '" data-date="' + dateLongue(t.dateDepart) + '" data-conducteur="' + e(nomComplet(c)) + '">' +
                        '<i class="fa fa-ticket"></i> Réserver une place</button>';
                }
                return '<div class="panel panel-default trajet-carte"><div class="panel-body"><div class="row">' +
                    '<div class="col-sm-8">' +
                    '<h3 class="trajet-route">' + route(t) + '</h3>' +
                    '<p class="trajet-infos"><span><i class="fa fa-calendar"></i> ' + dateLongue(t.dateDepart) + '</span> ' +
                    (t.lieu ? '<span><i class="fa fa-map-marker"></i> ' + e(t.lieu) + '</span> ' : '') +
                    '<span><i class="fa fa-road"></i> ' + t.distance + ' km</span></p>' +
                    (t.desc ? '<p class="trajet-desc">' + e(t.desc) + '</p>' : '') +
                    '<p class="trajet-conducteur">' + avatar(c, '') + e(nomComplet(c)) + '</p>' +
                    '</div>' +
                    '<div class="col-sm-4 trajet-action"><div class="trajet-places"><strong>' + t.places + '</strong> ' + (t.places > 1 ? 'places libres' : 'place libre') + '</div>' + action + '</div>' +
                    '</div></div></div>';
            }).join('');
        }

        h += '<div class="modal fade" id="modal-reservation" tabindex="-1" role="dialog" aria-labelledby="titre-reservation">' +
            '<div class="modal-dialog" role="document"><div class="modal-content">' +
            '<form method="post" data-formulaire="reserver">' +
            '<div class="modal-header"><button type="button" class="close" data-dismiss="modal" aria-label="Fermer"><span aria-hidden="true">&times;</span></button>' +
            '<h4 class="modal-title" id="titre-reservation">Réserver une place</h4></div>' +
            '<div class="modal-body"><input type="hidden" name="id" value="">' +
            '<div class="resume-trajet"><strong class="js-route"></strong><br><i class="fa fa-calendar"></i> <span class="js-date"></span> · <i class="fa fa-user"></i> <span class="js-conducteur"></span></div>' +
            '<div class="form-group"><label class="control-label" for="message">Message au conducteur <span class="text-muted">(facultatif)</span></label>' +
            '<textarea class="form-control" id="message" name="message" rows="3" maxlength="255" placeholder="Ex. : je serai au rendez-vous 10 minutes avant."></textarea></div>' +
            '<p class="text-muted small">Une place est retenue tout de suite ; le conducteur accepte ou refuse votre demande.</p></div>' +
            '<div class="modal-footer"><button type="button" class="btn btn-default" data-dismiss="modal">Annuler</button> ' +
            '<button type="submit" class="btn btn-primary"><i class="fa fa-check"></i> Confirmer la réservation</button></div>' +
            '</form></div></div></div>';

        return layoutMembre('voyageur', 'Rechercher un trajet', 'recherche', h);
    }

    function pageMesReservations() {
        var liste = mesReservations(), corps;
        var chercher = '<a class="btn btn-primary" href="AccueilV.html"><i class="fa fa-search"></i> ';
        if (!liste.length) {
            corps = etatVide('fa-ticket', 'Vous n\'avez pas encore de réservation.', chercher + 'Trouver un trajet</a>');
        } else {
            corps = tableau(['Trajet', 'Départ', 'Conducteur', 'Rendez-vous', ['Demandée le', 'hidden-xs'], 'Statut', 'Actions'],
                $.map(liste, function (r) {
                    var t = trajet(r.trajet), action, id = ' data-id="' + r.id + '"';
                    if (r.etat === 'refusee') {
                        action = bouton('btn-default', 'fa-times', 'Retirer', 'href="#" data-action="annulerReservation"' + id +
                            confirmation('Retirer cette demande refusée de votre liste ?', 'Retirer', 'btn-primary'));
                    } else {
                        action = bouton('btn-danger', 'fa-ban', 'Annuler', 'href="#" data-action="annulerReservation"' + id +
                            confirmation('Annuler votre réservation pour ' + t.titre + ' ? La place sera rendue au conducteur.', 'Annuler la réservation'));
                    }
                    return '<tr><td class="trajet-ligne">' + route(t) + '</td>' + celluleDate(t.dateDepart) +
                        '<td>' + e(nomComplet(utilisateur(t.conducteur))) + '</td><td>' + e(t.lieu) + '</td>' +
                        '<td class="date-cellule hidden-xs"><span class="hidden">' + instantIso(r.date) + '</span>' + instantFr(r.date, false) + '</td>' +
                        '<td>' + etiquetteReservation(r) + (t.etat === 'annuler' ? '<br><span class="label label-default">Trajet annulé</span>' : '') + '</td>' +
                        '<td class="actions">' + action + '</td></tr>';
                }).join(''), 1, 'desc');
        }
        return layoutMembre('voyageur', 'Mes réservations', 'reservations',
            '<div class="barre-actions">' + chercher + 'Rechercher un trajet</a></div>' +
            panneau('fa-ticket', 'Mes demandes de réservation', liste.length, '<div class="panel-body">' + corps + '</div>'));
    }

    /* ================================================================
     * Formulaires (équivalent des méthodes POST des contrôleurs)
     * ================================================================ */

    var FORMULAIRES = {
        connexion: function (v, $f) {
            var role = $f.attr('data-role'), login = $.trim(v.login || '').toLowerCase(), x = null, erreur = null;
            $.each(D.utilisateurs, function (i, u) {
                if (u.role === role && u.login.toLowerCase() === login) {
                    x = u;
                }
            });
            if (!x || !v.password) {
                erreur = 'Login ou mot de passe incorrect.';
            } else if (role !== 'admin' && x.etat === 'nouveau') {
                erreur = 'Votre compte est en attente de validation par l\'administrateur.';
            } else if (role !== 'admin' && x.etat !== 'valider') {
                erreur = 'Votre compte est désactivé. Contactez l\'administrateur.';
            }
            if (erreur) {
                afficherAlerte('erreur', erreur);
                return;
            }
            S[role] = x.id;
            ecrire(CLE_SESSION, S);
            aller(ESPACES[role].accueil);
        },

        inscription: function (v, $f) {
            var role = $f.attr('data-role');
            var er = verifierUtilisateur(v, true);
            if (!er.password && v.password !== v.confirmation) {
                er.confirmation = 'Les deux mots de passe ne correspondent pas.';
            }
            if (!er.login && loginPris(role, v.login, 0)) {
                er.login = 'Ce login est déjà utilisé.';
            }
            if (afficherErreurs(er, $f)) {
                return;
            }
            var x = { id: D.suivant.utilisateur++, role: role, etat: 'nouveau' };
            copierProfil(v, x);
            D.utilisateurs.push(x);
            sauver();
            flash('succes', 'Inscription enregistrée. Vous pourrez vous connecter dès que l\'administrateur aura validé votre compte.');
            aller(ESPACES[role].connexion);
        },

        modifierCompte: function (v, $f) {
            var x = utilisateur($f.attr('data-id'));
            if (!x) {
                aller('Accueil.html');
                return;
            }
            var er = verifierUtilisateur(v, false);
            if (!er.login && loginPris(x.role, v.login, x.id)) {
                er.login = 'Ce login est déjà utilisé par un autre ' + x.role + '.';
            }
            if (afficherErreurs(er, $f)) {
                return;
            }
            copierProfil(v, x);
            sauver();
            flash('succes', 'Compte modifié : ' + nomComplet(x) + '.');
            aller(x.role === 'conducteur' ? 'CompteConducteur.html' : 'CompteVoyageur.html');
        },

        profilAdmin: function (v, $f) {
            var er = {};
            if ($.trim(v.login || '').length < 3) {
                er.login = 'Le login doit contenir au moins 3 caractères.';
            } else if (loginPris('admin', v.login, moi.id)) {
                er.login = 'Ce login est déjà utilisé.';
            }
            if (v.password && v.password.length < 6) {
                er.password = 'Le mot de passe doit contenir au moins 6 caractères.';
            }
            if (afficherErreurs(er, $f)) {
                return;
            }
            moi.login = $.trim(v.login);
            sauver();
            flash('succes', 'Votre profil a été mis à jour.');
            aller('modifierProfilea.html');
        },

        profilConducteur: function (v, $f) {
            var er = verifierUtilisateur(v, false);
            if (!er.login && loginPris('conducteur', v.login, moi.id)) {
                er.login = 'Ce login est déjà utilisé.';
            }
            if (afficherErreurs(er, $f)) {
                return;
            }
            copierProfil(v, moi);
            sauver();
            flash('succes', 'Votre profil a été mis à jour.');
            aller('modifierProfilC.html');
        },

        trajet: function (v, $f) {
            var id = parseInt($f.attr('data-id'), 10) || 0, t = id ? trajet(id) : null;
            if (id && (!t || t.conducteur !== moi.id)) {
                aller('Gtrajet.html');
                return;
            }
            if (afficherErreurs(verifierTrajet(v), $f)) {
                return;
            }
            if (!t) {
                t = { id: D.suivant.trajet++, conducteur: moi.id, etat: 'en attente' };
                D.trajets.push(t);
            }
            t.depart = $.trim(v.lieu_depart);
            t.arrivee = $.trim(v.lieu_arrivee);
            t.titre = t.depart + ' → ' + t.arrivee;
            t.dateDepart = v.date_depart;
            t.dateArrivee = v.date_arrivee;
            t.distance = parseInt(v.distance, 10);
            t.places = parseInt(v.nb_places, 10);
            t.lieu = $.trim(v.lieu || '');
            t.desc = $.trim(v.desc_trajet || '');
            sauver();
            flash('succes', id ? 'Le trajet « ' + t.titre + ' » a été modifié.' :
                'Votre trajet « ' + t.titre + ' » a été publié. Il sera visible par les voyageurs après validation par l\'administrateur.');
            aller('Gtrajet.html');
        },

        reserver: function (v) {
            var t = trajet(v.id), erreur = null;
            var deja = filtrer(mesReservations(), function (r) { return t && r.trajet === t.id && r.etat !== 'refusee'; }).length > 0;
            if (!t || t.etat !== 'accepter') {
                erreur = 'Ce trajet n\'est plus disponible.';
            } else if (t.places <= 0) {
                erreur = 'Il n\'y a plus de place libre sur ce trajet.';
            } else if (deja) {
                erreur = 'Vous avez déjà réservé une place sur ce trajet.';
            }
            if (erreur) {
                flash('erreur', erreur);
                aller('AccueilV.html');
                return;
            }
            // la nouvelle demande remplace une ancienne demande refusée sur le même trajet
            retirer(D.reservations, function (r) { return r.voyageur === moi.id && r.trajet === t.id && r.etat === 'refusee'; });
            t.places -= 1;
            D.reservations.push({
                id: D.suivant.reservation++, trajet: t.id, voyageur: moi.id, date: new Date().getTime(),
                message: $.trim(v.message || ''), etat: 'en attente'
            });
            sauver();
            flash('succes', 'Votre demande de réservation pour « ' + t.titre + ' » a été envoyée au conducteur.');
            aller('mesReservations.html');
        }
    };

    /* ================================================================
     * Actions (liens des tableaux : valider, supprimer, refuser…)
     * ================================================================ */

    function changerEtatCompte($a, etat, verbe) {
        var x = utilisateur($a.attr('data-id'));
        if (x) {
            x.etat = etat;
            sauver();
            flash('succes', 'Compte ' + verbe + ' : ' + nomComplet(x) + '.');
        }
        aller(x && x.role === 'voyageur' ? 'CompteVoyageur.html' : 'CompteConducteur.html');
    }

    function changerEtatTrajet($a, etat, message) {
        var t = trajet($a.attr('data-id'));
        if (t) {
            t.etat = etat;
            sauver();
            flash('succes', message.replace('%s', t.titre));
        }
        aller($a.attr('data-retour') === 'accueil' ? 'Accueil.html' : 'trajetsPublier.html');
    }

    function rendrePlace(r) {
        var t = trajet(r.trajet);
        if (t && r.etat !== 'refusee') {
            t.places += 1;
        }
    }

    var ACTIONS = {
        deconnexion: function ($a) {
            var role = $a.attr('data-role');
            delete S[role];
            ecrire(CLE_SESSION, S);
            flash('succes', 'Vous êtes déconnecté.');
            aller(ESPACES[role].connexion);
        },

        reinitialiser: function () {
            effacer(CLE_DONNEES);
            effacer(CLE_SESSION);
            effacer(CLE_FLASH);
            aller('index.html');
        },

        validerCompte: function ($a) {
            changerEtatCompte($a, 'valider', 'validé');
        },

        desactiverCompte: function ($a) {
            changerEtatCompte($a, 'desactiver', 'désactivé');
        },

        supprimerCompte: function ($a) {
            var x = utilisateur($a.attr('data-id'));
            if (!x) {
                aller('Accueil.html');
                return;
            }
            if (x.role === 'conducteur') {
                var ids = {};
                $.each(D.trajets, function (i, t) {
                    if (t.conducteur === x.id) {
                        ids[t.id] = true;
                    }
                });
                retirer(D.reservations, function (r) { return ids[r.trajet]; });
                retirer(D.trajets, function (t) { return ids[t.id]; });
            } else {
                $.each(D.reservations, function (i, r) {
                    if (r.voyageur === x.id) {
                        rendrePlace(r);
                    }
                });
                retirer(D.reservations, function (r) { return r.voyageur === x.id; });
            }
            retirer(D.utilisateurs, function (u) { return u.id === x.id; });
            if (S[x.role] === x.id) {
                delete S[x.role];
                ecrire(CLE_SESSION, S);
            }
            sauver();
            flash('succes', 'Compte supprimé : ' + nomComplet(x) + '.');
            aller(x.role === 'conducteur' ? 'CompteConducteur.html' : 'CompteVoyageur.html');
        },

        validerTrajet: function ($a) {
            changerEtatTrajet($a, 'accepter', 'Le trajet « %s » a été validé : il est visible par les voyageurs.');
        },

        annulerTrajet: function ($a) {
            changerEtatTrajet($a, 'annuler', 'Le trajet « %s » a été annulé.');
        },

        supprimerTrajet: function ($a) {
            var t = trajet($a.attr('data-id'));
            if (t && t.conducteur === moi.id) {
                retirer(D.reservations, function (r) { return r.trajet === t.id; });
                retirer(D.trajets, function (x) { return x.id === t.id; });
                sauver();
                flash('succes', 'Le trajet « ' + t.titre + ' » a été supprimé.');
            }
            aller('Gtrajet.html');
        },

        accepterDemande: function ($a) {
            var r = reservation($a.attr('data-id')), t = r ? trajet(r.trajet) : null;
            if (r && t && t.conducteur === moi.id && r.etat === 'en attente') {
                r.etat = 'acceptee';
                sauver();
                flash('succes', 'Demande acceptée : ' + nomComplet(utilisateur(r.voyageur)) + ', ' + t.titre + '.');
            }
            aller('Gdemande.html');
        },

        refuserDemande: function ($a) {
            var r = reservation($a.attr('data-id')), t = r ? trajet(r.trajet) : null;
            if (r && t && t.conducteur === moi.id && r.etat !== 'refusee') {
                rendrePlace(r);
                r.etat = 'refusee';
                sauver();
                flash('succes', 'Demande refusée : ' + nomComplet(utilisateur(r.voyageur)) + ', ' + t.titre + '. La place est de nouveau libre.');
            }
            aller('Gdemande.html');
        },

        annulerReservation: function ($a) {
            var r = reservation($a.attr('data-id'));
            if (r && r.voyageur === moi.id) {
                var t = trajet(r.trajet), titre = t ? t.titre : '';
                rendrePlace(r);
                retirer(D.reservations, function (x) { return x.id === r.id; });
                sauver();
                flash('succes', r.etat === 'refusee' ?
                    'La demande refusée pour « ' + titre + ' » a été retirée de votre liste.' :
                    'Votre réservation pour « ' + titre + ' » a été annulée.');
            }
            aller('mesReservations.html');
        }
    };

    /* ================================================================
     * Pages et démarrage
     * ================================================================ */

    var PAGES = {
        index: { rendu: null },
        login: { rendu: function () { return pageConnexion('admin'); }, classe: 'body-Login-back' },
        Accueil: { role: 'admin', rendu: pageAccueilAdmin },
        CompteConducteur: { role: 'admin', rendu: function () { return pageComptes('conducteur'); } },
        CompteVoyageur: { role: 'admin', rendu: function () { return pageComptes('voyageur'); } },
        modifierCond: { role: 'admin', rendu: function () { return pageModifierCompte('conducteur'); } },
        modifierVoy: { role: 'admin', rendu: function () { return pageModifierCompte('voyageur'); } },
        trajetsPublier: { role: 'admin', rendu: pageTrajetsAdmin },
        modifierProfilea: { role: 'admin', rendu: pageProfilAdmin },
        loginC: { rendu: function () { return pageConnexion('conducteur'); } },
        Sinscrire: { rendu: function () { return pageInscription('conducteur'); } },
        AccueilC: { role: 'conducteur', rendu: pageAccueilConducteur },
        Gtrajet: { role: 'conducteur', rendu: pageMesTrajets },
        ajouterTr: { role: 'conducteur', rendu: pageFormulaireTrajet },
        modifierTr: { role: 'conducteur', rendu: pageFormulaireTrajet },
        Gdemande: { role: 'conducteur', rendu: pageDemandes },
        modifierProfilC: { role: 'conducteur', rendu: pageProfilConducteur },
        loginV: { rendu: function () { return pageConnexion('voyageur'); } },
        SinscrireV: { rendu: function () { return pageInscription('voyageur'); } },
        AccueilV: { role: 'voyageur', rendu: pageRecherche },
        mesReservations: { role: 'voyageur', rendu: pageMesReservations }
    };

    function demarrer() {
        charger();
        var def = PAGES[page];
        if (!def) {
            return;
        }
        if (def.role) {
            moi = connecte(def.role);
            if (!moi) {
                window.location.replace(ESPACES[def.role].connexion);
                return;
            }
        }
        if (def.rendu) {
            var html = def.rendu();
            if (html === null) {
                return; // redirection en cours
            }
            $(document.body).prepend(html);
        }
        if (def.classe) {
            $(document.body).addClass(def.classe);
        }
        $(document.body).append(
            '<div class="badge-demo" role="note">Démo<span class="badge-demo-detail"> · projet</span> 2017<span class="badge-demo-detail"> · données fictives</span>' +
            '<a href="#" data-action="reinitialiser" title="Réinitialiser la démo" data-confirm="Réinitialiser la démo ? Les comptes, trajets et réservations reviennent à leur état de départ et vous serez déconnecté." data-confirm-bouton="Réinitialiser" data-confirm-classe="btn-primary">' +
            '<i class="fa fa-refresh"></i><span class="badge-demo-detail"> Réinitialiser la démo</span></a>' +
            '</div>');
    }

    /* Ces gestionnaires sont posés après ceux de covoit.js : un formulaire
       invalide est arrêté par covoit.js avant d'arriver ici. */
    $(document).on('submit', 'form[data-formulaire]', function (ev) {
        ev.preventDefault();
        var $f = $(this), v = {}, f = FORMULAIRES[$f.attr('data-formulaire')];
        $.each($f.serializeArray(), function (i, c) {
            v[c.name] = c.value;
        });
        if (f) {
            f(v, $f);
        }
    });

    $(document).on('click', '[data-action]', function (ev) {
        ev.preventDefault();
        var $a = $(this), f = ACTIONS[$a.attr('data-action')];
        if (f) {
            f($a);
        }
    });

    /* Pages de connexion : un clic sur un compte de démonstration remplit le formulaire. */
    $(document).on('click', '.comptes-demo [data-login]', function (ev) {
        ev.preventDefault();
        var $c = $(this);
        $c.addClass('active').siblings().removeClass('active');
        $('#login').val($c.attr('data-login'));
        if (!$('#password').val()) {
            $('#password').val('demo123');
        }
        $('.zone-alertes').empty();
        $('.panel-connexion button[type=submit]').focus();
    });

    demarrer();

}(jQuery, window, document));
