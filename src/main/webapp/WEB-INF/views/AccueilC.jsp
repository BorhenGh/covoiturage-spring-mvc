<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="titrePage" value="Espace conducteur" />
<c:set var="espace" value="conducteur" />
<c:set var="menu" value="accueil" />
<%@ include file="inc/membre-haut.jspf" %>
        <p class="page-sous-titre">Bonjour <c:out value="${conducConnecter.prenom}" />, voici où en sont vos trajets.</p>

        <div class="row">
            <div class="col-sm-6 col-md-3">
                <div class="tuile">
                    <i class="fa fa-road"></i>
                    <div class="tuile-chiffre">${nbTrajets}</div>
                    <div class="tuile-libelle">Trajets publiés</div>
                    <a href="Gtrajet.html">Mes trajets <i class="fa fa-arrow-right"></i></a>
                </div>
            </div>
            <div class="col-sm-6 col-md-3">
                <div class="tuile tuile-bleu">
                    <i class="fa fa-calendar"></i>
                    <div class="tuile-chiffre">${nbTrajetsAVenir}</div>
                    <div class="tuile-libelle">Trajets à venir</div>
                    <a href="Gtrajet.html">Voir le détail <i class="fa fa-arrow-right"></i></a>
                </div>
            </div>
            <div class="col-sm-6 col-md-3">
                <div class="tuile tuile-nuit">
                    <i class="fa fa-clock-o"></i>
                    <div class="tuile-chiffre">${nbTrajetsAttente}</div>
                    <div class="tuile-libelle">En attente de validation</div>
                    <span class="text-muted small">Validation par l'administrateur</span>
                </div>
            </div>
            <div class="col-sm-6 col-md-3">
                <div class="tuile tuile-orange">
                    <i class="fa fa-inbox"></i>
                    <div class="tuile-chiffre">${nbDemandes}</div>
                    <div class="tuile-libelle">Demandes à traiter</div>
                    <a href="Gdemande.html">Répondre <i class="fa fa-arrow-right"></i></a>
                </div>
            </div>
        </div>

        <div class="panel panel-default">
            <div class="panel-heading"><i class="fa fa-hand-o-right"></i> Que voulez-vous faire ?</div>
            <div class="panel-body">
                <div class="barre-actions">
                    <a class="btn btn-primary" href="ajouterTr.html"><i class="fa fa-plus-circle"></i> Publier un trajet</a>
                    <a class="btn btn-default" href="Gtrajet.html"><i class="fa fa-road"></i> Gérer mes trajets</a>
                    <a class="btn btn-default" href="Gdemande.html"><i class="fa fa-inbox"></i> Voir les demandes</a>
                    <a class="btn btn-default" href="modifierProfilC.html"><i class="fa fa-user"></i> Modifier mon profil</a>
                </div>
                <p class="text-muted"><i class="fa fa-info-circle"></i> Un trajet publié est proposé aux voyageurs dès que l'administrateur l'a validé. Chaque réservation retient une place ; vous acceptez ou refusez la demande.</p>
            </div>
        </div>
<%@ include file="inc/membre-bas.jspf" %>
