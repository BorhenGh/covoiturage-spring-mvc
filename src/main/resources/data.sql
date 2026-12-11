-- =====================================================================
-- Jeu de données initial (FICTIF) pour la base MySQL « Covoiturage ».
--
-- Hibernate crée les tables au premier démarrage (hbm2ddl.auto=update) ;
-- ce fichier n'est PAS exécuté automatiquement. Après ce premier démarrage :
--
--     mysql -u root Covoiturage < src/main/resources/data.sql
--
-- Tous les noms, numéros de CIN, adresses et e-mails sont inventés.
-- Comptes de démonstration (mots de passe stockés en clair, comme le fait
-- l'application : à ne jamais utiliser en production) :
--   administrateur : admin            / admin123
--   conducteur     : sami.bensalah    / demo123   (les autres aussi : demo123)
--   voyageur       : hamza.ferchichi  / demo123
-- Les dates des trajets sont calculées à partir du jour d'exécution.
-- =====================================================================

SET NAMES utf8;

-- Utilisateurs (héritage JOINED : une ligne dans `User` + une ligne dans la table du rôle)
INSERT INTO `User` (idUser, nom, prenom, etat, cin, age, ville, code_p, adresse, mail, login, password) VALUES
 (1,  'Administrateur', 'Compte', 'valider',     1000001, 40, 'Tunis',    1000, 'Siège (adresse fictive)',          'admin@example.com',           'admin',           'admin123'),
 (2,  'Ben Salah',  'Sami',    'valider',     8451236, 34, 'Tunis',    1000, 'Rue de Marseille, Tunis',          'sami.bensalah@example.com',   'sami.bensalah',   'demo123'),
 (3,  'Trabelsi',   'Amira',   'valider',     7523914, 29, 'Sousse',   4000, 'Avenue Habib Bourguiba, Sousse',   'amira.trabelsi@example.com',  'amira.trabelsi',  'demo123'),
 (4,  'Jaziri',     'Karim',   'valider',     5219874, 41, 'Sfax',     3000, 'Route de Tunis km 3, Sfax',        'karim.jaziri@example.com',    'karim.jaziri',    'demo123'),
 (5,  'Chaabane',   'Nour',    'valider',     9347812, 26, 'Nabeul',   8000, 'Avenue Farhat Hached, Nabeul',     'nour.chaabane@example.com',   'nour.chaabane',   'demo123'),
 (6,  'Mejri',      'Walid',   'desactiver',  6128457, 38, 'Bizerte',  7000, 'Rue d''Espagne, Bizerte',          'walid.mejri@example.com',     'walid.mejri',     'demo123'),
 (7,  'Gharbi',     'Ines',    'nouveau',     8896321, 31, 'Monastir', 5000, 'Route de la Corniche, Monastir',   'ines.gharbi@example.com',     'ines.gharbi',     'demo123'),
 (8,  'Ferchichi',  'Hamza',   'valider',    11203458, 24, 'Tunis',    1000, 'Cité El Khadra, Tunis',            'hamza.ferchichi@example.com', 'hamza.ferchichi', 'demo123'),
 (9,  'Ayari',      'Mariem',  'valider',    12457893, 22, 'Sousse',   4000, 'Rue de Paris, Sousse',             'mariem.ayari@example.com',    'mariem.ayari',    'demo123'),
 (10, 'Dridi',      'Oussama', 'valider',    10984532, 27, 'Sfax',     3000, 'Avenue Hédi Chaker, Sfax',         'oussama.dridi@example.com',   'oussama.dridi',   'demo123'),
 (11, 'Khelifi',    'Salma',   'valider',     9781236, 30, 'Tunis',    1000, 'Rue de Rome, Tunis',               'salma.khelifi@example.com',   'salma.khelifi',   'demo123'),
 (12, 'Laabidi',    'Aymen',   'valider',     7415963, 35, 'Kairouan', 3100, 'Avenue de la République, Kairouan', 'aymen.laabidi@example.com',  'aymen.laabidi',   'demo123'),
 (13, 'Jlassi',     'Rania',   'nouveau',    13574268, 21, 'Monastir', 5000, 'Rue Ibn Khaldoun, Monastir',       'rania.jlassi@example.com',    'rania.jlassi',    'demo123'),
 (14, 'Sassi',      'Mehdi',   'nouveau',    11478523, 28, 'Bizerte',  7000, 'Corniche de Bizerte',              'mehdi.sassi@example.com',     'mehdi.sassi',     'demo123');

INSERT INTO Administrateur (idUser) VALUES (1);
INSERT INTO Conducteur (idUser) VALUES (2), (3), (4), (5), (6), (7);
INSERT INTO Voyageur (idUser) VALUES (8), (9), (10), (11), (12), (13), (14);

-- Trajets : etat = 'en attente' (à valider), 'accepter' (validé) ou 'annuler'
-- nb_places = places encore libres
INSERT INTO Trajet (idTrajet, idConducteur, titre, lieu_depart, lieu_arrivee, lieu, date_depart, date_arrivee, distance, nb_places, desc_trajet, etat) VALUES
 (1,  2, 'Tunis → Sousse',    'Tunis',    'Sousse',   'Gare routière Bab Saadoun',     CURDATE() + INTERVAL 2 DAY,  CURDATE() + INTERVAL 2 DAY,  140, 2, 'Départ à 7h30 par l''autoroute A1. Un bagage cabine par personne.', 'accepter'),
 (2,  2, 'Tunis → Bizerte',   'Tunis',    'Bizerte',  'Place Pasteur',                 CURDATE() + INTERVAL 5 DAY,  CURDATE() + INTERVAL 5 DAY,  65,  3, 'Départ à 17h. Retour possible le dimanche soir.', 'accepter'),
 (3,  3, 'Sousse → Tunis',    'Sousse',   'Tunis',    'Gare de Sousse',                CURDATE() + INTERVAL 3 DAY,  CURDATE() + INTERVAL 3 DAY,  140, 3, 'Départ à 6h45, arrivée prévue avant 9h au centre-ville.', 'accepter'),
 (4,  3, 'Sousse → Monastir', 'Sousse',   'Monastir', 'Devant la faculté de médecine', CURDATE() + INTERVAL 1 DAY,  CURDATE() + INTERVAL 1 DAY,  22,  4, 'Trajet quotidien, départ à 8h.', 'accepter'),
 (5,  4, 'Sfax → Tunis',      'Sfax',     'Tunis',    'Station-service route de Tunis', CURDATE() + INTERVAL 4 DAY, CURDATE() + INTERVAL 4 DAY,  270, 2, 'Départ à 6h, une pause à El Jem.', 'accepter'),
 (6,  4, 'Sfax → Gabès',      'Sfax',     'Gabès',    'Bab Bhar',                      CURDATE() + INTERVAL 8 DAY,  CURDATE() + INTERVAL 8 DAY,  137, 3, 'Départ à 9h, retour le lendemain.', 'en attente'),
 (7,  5, 'Nabeul → Tunis',    'Nabeul',   'Tunis',    'Gare de Nabeul',                CURDATE() + INTERVAL 2 DAY,  CURDATE() + INTERVAL 2 DAY,  67,  3, 'Départ à 7h15, dépose possible place Barcelone.', 'accepter'),
 (8,  5, 'Hammamet → Kairouan', 'Hammamet', 'Kairouan', 'Parking de la médina de Yasmine', CURDATE() + INTERVAL 6 DAY, CURDATE() + INTERVAL 6 DAY, 95, 3, 'Départ à 10h. Voiture climatisée, non-fumeur.', 'accepter'),
 (9,  2, 'Tunis → Tabarka',   'Tunis',    'Tabarka',  'Gare routière Bab Saadoun',     CURDATE() + INTERVAL 10 DAY, CURDATE() + INTERVAL 10 DAY, 175, 3, 'Week-end à Tabarka, départ à 16h.', 'en attente'),
 (10, 3, 'Monastir → Mahdia', 'Monastir', 'Mahdia',   'Marina de Monastir',            CURDATE() - INTERVAL 4 DAY,  CURDATE() - INTERVAL 4 DAY,  45,  2, 'Départ à 18h.', 'accepter'),
 (11, 4, 'Sfax → Djerba',     'Sfax',     'Djerba',   'Bab Bhar',                      CURDATE() + INTERVAL 12 DAY, CURDATE() + INTERVAL 12 DAY, 230, 3, 'Traversée par le bac de Jorf, départ à 8h.', 'accepter'),
 (12, 5, 'Nabeul → Sousse',   'Nabeul',   'Sousse',   'Gare de Nabeul',                CURDATE() + INTERVAL 7 DAY,  CURDATE() + INTERVAL 7 DAY,  100, 3, 'Départ à 8h par Hammamet et l''autoroute.', 'annuler'),
 (13, 6, 'Bizerte → Tunis',   'Bizerte',  'Tunis',    'Vieux port de Bizerte',         CURDATE() - INTERVAL 10 DAY, CURDATE() - INTERVAL 10 DAY, 65,  3, 'Départ à 7h.', 'accepter');

-- Réservations : etat = 'en attente', 'acceptee' ou 'refusee' (réponse du conducteur)
INSERT INTO Reservation (idRese, idTrajet, idVoyageur, date_reserv, contenu_reserv, etat) VALUES
 (1, 1,  8,  NOW() - INTERVAL 1 DAY,  'Bonjour, je serai au rendez-vous à 7h20.', 'acceptee'),
 (2, 3,  9,  NOW() - INTERVAL 5 HOUR, 'Est-il possible de me déposer à Tunis Marine ?', 'en attente'),
 (3, 5,  10, NOW() - INTERVAL 2 HOUR, NULL, 'en attente'),
 (4, 1,  11, NOW() - INTERVAL 3 HOUR, 'J''ai une petite valise.', 'en attente'),
 (5, 8,  12, NOW() - INTERVAL 2 DAY,  NULL, 'acceptee'),
 (6, 2,  8,  NOW() - INTERVAL 3 DAY,  'Je peux partir plus tôt si besoin.', 'refusee'),
 (7, 10, 9,  NOW() - INTERVAL 6 DAY,  NULL, 'acceptee');
