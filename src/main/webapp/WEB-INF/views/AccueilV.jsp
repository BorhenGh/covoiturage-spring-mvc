<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%-- Accueil du voyageur : recherche de trajets et réservation --%>
<fmt:setLocale value="fr_FR" />
<c:set var="titrePage" value="Rechercher un trajet" />
<c:set var="espace" value="voyageur" />
<c:set var="menu" value="recherche" />
<jsp:useBean id="maintenant" class="java.util.Date" />
<fmt:formatDate var="aujourdhui" value="${maintenant}" pattern="yyyy-MM-dd" />
<%@ include file="inc/membre-haut.jspf" %>
        <p class="page-sous-titre">Bonjour <c:out value="${voyConnecter.prenom}" />, où allez-vous ?</p>

        <div class="panel panel-default panel-recherche">
            <div class="panel-body">
                <form action="AccueilV.html" method="get">
                    <div class="row">
                        <div class="col-sm-6 col-md-4">
                            <div class="form-group">
                                <label class="control-label" for="depart">Départ</label>
                                <input type="text" class="form-control" id="depart" name="depart" list="villes" value="<c:out value='${depart}' />" placeholder="Toutes les villes">
                            </div>
                        </div>
                        <div class="col-sm-6 col-md-4">
                            <div class="form-group">
                                <label class="control-label" for="arrivee">Arrivée</label>
                                <input type="text" class="form-control" id="arrivee" name="arrivee" list="villes" value="<c:out value='${arrivee}' />" placeholder="Toutes les villes">
                            </div>
                        </div>
                        <div class="col-sm-6 col-md-2">
                            <div class="form-group">
                                <label class="control-label" for="date">Date</label>
                                <input type="date" class="form-control" id="date" name="date" value="<c:out value='${date}' />" min="${aujourdhui}">
                            </div>
                        </div>
                        <div class="col-sm-6 col-md-2">
                            <div class="form-group">
                                <label class="control-label hidden-xs">&nbsp;</label>
                                <button type="submit" class="btn btn-primary btn-block"><i class="fa fa-search"></i> Rechercher</button>
                            </div>
                        </div>
                    </div>
                </form>
                <datalist id="villes">
                    <option value="Tunis"><option value="Ariana"><option value="Ben Arous"><option value="La Marsa">
                    <option value="Bizerte"><option value="Béja"><option value="Jendouba"><option value="Tabarka">
                    <option value="Le Kef"><option value="Zaghouan"><option value="Nabeul"><option value="Hammamet">
                    <option value="Kélibia"><option value="Sousse"><option value="Monastir"><option value="Mahdia">
                    <option value="Kairouan"><option value="Sfax"><option value="Gabès"><option value="Médenine">
                    <option value="Djerba"><option value="Zarzis"><option value="Tataouine"><option value="Gafsa">
                    <option value="Tozeur"><option value="Kasserine"><option value="Sidi Bouzid"><option value="Kébili">
                </datalist>
            </div>
        </div>

        <h4>
            <c:choose>
                <c:when test="${fn:length(listT) == 0}">Aucun trajet trouvé</c:when>
                <c:when test="${fn:length(listT) == 1}">1 trajet disponible</c:when>
                <c:otherwise>${fn:length(listT)} trajets disponibles</c:otherwise>
            </c:choose>
            <c:if test="${recherche}"><small><a href="AccueilV.html"><i class="fa fa-times"></i> Effacer la recherche</a></small></c:if>
        </h4>

        <c:choose>
            <c:when test="${empty listT}">
                <div class="panel panel-default">
                    <div class="etat-vide">
                        <i class="fa fa-road"></i>
                        <p>${recherche ? 'Aucun trajet ne correspond à votre recherche. Essayez une autre date ou une autre ville.' : 'Aucun trajet à venir pour le moment.'}</p>
                        <c:if test="${recherche}"><a class="btn btn-default" href="AccueilV.html">Voir tous les trajets</a></c:if>
                    </div>
                </div>
            </c:when>
            <c:otherwise>
                <c:forEach items="${listT}" var="tr">
                <c:set var="routeTr"><c:out value="${tr.lieu_depart} → ${tr.lieu_arrivee}" /></c:set>
                <c:set var="dateTr"><fmt:formatDate value="${tr.date_depart}" pattern="EEE dd/MM/yyyy" /></c:set>
                <c:set var="conducteurTr"><c:out value="${tr.conducteur.prenom} ${tr.conducteur.nom}" /></c:set>
                <div class="panel panel-default trajet-carte">
                    <div class="panel-body">
                        <div class="row">
                            <div class="col-sm-8">
                                <h3 class="trajet-route"><c:out value="${tr.lieu_depart}" /> <i class="fa fa-long-arrow-right"></i> <c:out value="${tr.lieu_arrivee}" /></h3>
                                <p class="trajet-infos">
                                    <span><i class="fa fa-calendar"></i> ${dateTr}</span>
                                    <c:if test="${not empty tr.lieu}"><span><i class="fa fa-map-marker"></i> <c:out value="${tr.lieu}" /></span></c:if>
                                    <span><i class="fa fa-road"></i> ${tr.distance} km</span>
                                </p>
                                <c:if test="${not empty tr.desc_trajet}"><p class="trajet-desc"><c:out value="${tr.desc_trajet}" /></p></c:if>
                                <p class="trajet-conducteur"><span class="avatar avatar-sm"><c:out value="${fn:substring(tr.conducteur.prenom, 0, 1)}${fn:substring(tr.conducteur.nom, 0, 1)}" /></span>${conducteurTr}</p>
                            </div>
                            <div class="col-sm-4 trajet-action">
                                <div class="trajet-places"><strong>${tr.nb_places}</strong> ${tr.nb_places > 1 ? 'places libres' : 'place libre'}</div>
                                <c:choose>
                                    <c:when test="${dejaReserves[tr.id]}">
                                        <span class="label label-info">Déjà réservé</span>
                                        <p><a href="mesReservations.html">Voir mes réservations</a></p>
                                    </c:when>
                                    <c:otherwise>
                                        <button type="button" class="btn btn-primary" data-toggle="modal" data-target="#modal-reservation" data-id="${tr.id}" data-route="${routeTr}" data-date="${dateTr}" data-conducteur="${conducteurTr}"><i class="fa fa-ticket"></i> Réserver une place</button>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>
                    </div>
                </div>
                </c:forEach>
            </c:otherwise>
        </c:choose>

        <div class="modal fade" id="modal-reservation" tabindex="-1" role="dialog" aria-labelledby="titre-reservation">
            <div class="modal-dialog" role="document">
                <div class="modal-content">
                    <form action="reserverTr.html" method="post">
                        <div class="modal-header">
                            <button type="button" class="close" data-dismiss="modal" aria-label="Fermer"><span aria-hidden="true">&times;</span></button>
                            <h4 class="modal-title" id="titre-reservation">Réserver une place</h4>
                        </div>
                        <div class="modal-body">
                            <input type="hidden" name="id" value="">
                            <div class="resume-trajet">
                                <strong class="js-route"></strong><br>
                                <i class="fa fa-calendar"></i> <span class="js-date"></span> · <i class="fa fa-user"></i> <span class="js-conducteur"></span>
                            </div>
                            <div class="form-group">
                                <label class="control-label" for="message">Message au conducteur <span class="text-muted">(facultatif)</span></label>
                                <textarea class="form-control" id="message" name="message" rows="3" maxlength="255" placeholder="Ex. : je serai au rendez-vous 10 minutes avant."></textarea>
                            </div>
                            <p class="text-muted small">Une place est retenue tout de suite ; le conducteur accepte ou refuse votre demande.</p>
                        </div>
                        <div class="modal-footer">
                            <button type="button" class="btn btn-default" data-dismiss="modal">Annuler</button>
                            <button type="submit" class="btn btn-primary"><i class="fa fa-check"></i> Confirmer la réservation</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
<%@ include file="inc/membre-bas.jspf" %>
