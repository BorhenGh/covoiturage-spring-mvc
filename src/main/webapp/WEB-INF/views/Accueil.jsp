<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="titrePage" value="Tableau de bord" />
<c:set var="menu" value="accueil" />
<%@ include file="inc/admin-haut.jspf" %>
        <p class="page-sous-titre">Bienvenue, <c:out value="${adminConnecter.login}" />. Voici les chiffres de la plateforme.</p>

        <div class="row">
            <div class="col-sm-6 col-lg-3">
                <div class="tuile">
                    <i class="fa fa-car"></i>
                    <div class="tuile-chiffre">${nbConducteurs}</div>
                    <div class="tuile-libelle">Conducteurs</div>
                    <a href="CompteConducteur.html">Gérer les comptes <i class="fa fa-arrow-right"></i></a>
                </div>
            </div>
            <div class="col-sm-6 col-lg-3">
                <div class="tuile tuile-bleu">
                    <i class="fa fa-users"></i>
                    <div class="tuile-chiffre">${nbVoyageurs}</div>
                    <div class="tuile-libelle">Voyageurs</div>
                    <a href="CompteVoyageur.html">Gérer les comptes <i class="fa fa-arrow-right"></i></a>
                </div>
            </div>
            <div class="col-sm-6 col-lg-3">
                <div class="tuile tuile-orange">
                    <i class="fa fa-road"></i>
                    <div class="tuile-chiffre">${nbTrajets}</div>
                    <div class="tuile-libelle">Trajets publiés</div>
                    <a href="trajetsPublier.html">Voir les trajets <i class="fa fa-arrow-right"></i></a>
                </div>
            </div>
            <div class="col-sm-6 col-lg-3">
                <div class="tuile tuile-nuit">
                    <i class="fa fa-ticket"></i>
                    <div class="tuile-chiffre">${nbReservations}</div>
                    <div class="tuile-libelle">Réservations</div>
                    <span class="text-muted small"><c:choose><c:when test="${nbReservationsAttente == 0}">Toutes ont reçu une réponse</c:when><c:otherwise>dont ${nbReservationsAttente} en attente de réponse</c:otherwise></c:choose></span>
                </div>
            </div>
        </div>

        <div class="row">
            <div class="col-lg-7">
                <div class="panel panel-default">
                    <div class="panel-heading"><i class="fa fa-clock-o"></i> Trajets à valider <span class="badge">${nbTrajetsAttente}</span></div>
                    <c:choose>
                        <c:when test="${empty trajetsAValider}">
                            <div class="etat-vide"><i class="fa fa-check-circle"></i>Aucun trajet en attente de validation.</div>
                        </c:when>
                        <c:otherwise>
                            <div class="table-responsive">
                                <table class="table table-hover">
                                    <thead>
                                        <tr><th>Trajet</th><th>Départ</th><th>Actions</th></tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach items="${trajetsAValider}" var="tr">
                                        <tr>
                                            <td class="trajet-ligne"><c:out value="${tr.lieu_depart}" /> <i class="fa fa-long-arrow-right"></i> <c:out value="${tr.lieu_arrivee}" /><small class="trajet-par">par <c:out value="${tr.conducteur.prenom} ${tr.conducteur.nom}" /></small></td>
                                            <td class="date-cellule"><fmt:formatDate value="${tr.date_depart}" pattern="dd/MM/yyyy" /></td>
                                            <td class="actions">
                                                <a class="btn btn-success btn-xs" href="validerTr.html?id=${tr.id}&amp;retour=accueil" title="Valider"><i class="fa fa-check"></i><span class="btn-libelle"> Valider</span></a>
                                                <a class="btn btn-danger btn-xs" href="annulerTr.html?id=${tr.id}&amp;retour=accueil" data-confirm="Annuler ce trajet ? Il ne sera pas proposé aux voyageurs." data-confirm-bouton="Annuler le trajet" title="Annuler"><i class="fa fa-ban"></i><span class="btn-libelle"> Annuler</span></a>
                                            </td>
                                        </tr>
                                        </c:forEach>
                                    </tbody>
                                </table>
                            </div>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
            <div class="col-lg-5">
                <div class="panel panel-default">
                    <div class="panel-heading"><i class="fa fa-user-plus"></i> Inscriptions à valider</div>
                    <div class="list-group liste-a-traiter">
                        <a class="list-group-item" href="CompteConducteur.html"><span class="badge">${nbConducteursAttente}</span><i class="fa fa-car fa-fw"></i> Conducteurs</a>
                        <a class="list-group-item" href="CompteVoyageur.html"><span class="badge">${nbVoyageursAttente}</span><i class="fa fa-users fa-fw"></i> Voyageurs</a>
                    </div>
                </div>
                <div class="panel panel-default">
                    <div class="panel-heading"><i class="fa fa-pie-chart"></i> Trajets par statut</div>
                    <div class="panel-body">
                        <div id="graphe-trajets" data-valides="${nbTrajetsValides}" data-attente="${nbTrajetsAttente}" data-annules="${nbTrajetsAnnules}"></div>
                        <ul class="legende-graphe">
                            <li><i style="background-color:#16a085"></i>Validés (${nbTrajetsValides})</li>
                            <li><i style="background-color:#e67e22"></i>En attente (${nbTrajetsAttente})</li>
                            <li><i style="background-color:#c0392b"></i>Annulés (${nbTrajetsAnnules})</li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
<%@ include file="inc/admin-bas.jspf" %>
