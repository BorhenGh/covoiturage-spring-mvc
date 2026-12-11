<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="titrePage" value="Trajets publiés" />
<c:set var="menu" value="trajets" />
<%@ include file="inc/admin-haut.jspf" %>
        <p class="page-sous-titre">Un trajet n'est proposé aux voyageurs qu'après sa validation.</p>
        <div class="panel panel-default">
            <div class="panel-heading"><i class="fa fa-road"></i> Tous les trajets <span class="badge">${fn:length(listT)}</span></div>
            <div class="panel-body">
                <c:choose>
                    <c:when test="${empty listT}">
                        <div class="etat-vide"><i class="fa fa-road"></i><p>Aucun trajet publié pour le moment.</p></div>
                    </c:when>
                    <c:otherwise>
                        <table class="table table-striped table-bordered table-hover js-datatable" data-tri-colonne="6">
                            <thead>
                                <tr>
                                    <th>Trajet</th>
                                    <th>Conducteur</th>
                                    <th>Départ</th>
                                    <th class="hidden-xs hidden-sm hidden-md">Rendez-vous</th>
                                    <th class="hidden-xs hidden-sm hidden-md">Distance</th>
                                    <th>Places libres</th>
                                    <th>Statut</th>
                                    <th class="no-sort">Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${listT}" var="tr">
                                <c:set var="routeTr"><c:out value="${tr.lieu_depart} → ${tr.lieu_arrivee}" /></c:set>
                                <tr>
                                    <td class="trajet-ligne"><c:out value="${tr.lieu_depart}" /> <i class="fa fa-long-arrow-right"></i> <c:out value="${tr.lieu_arrivee}" /></td>
                                    <td><c:out value="${tr.conducteur.prenom} ${tr.conducteur.nom}" /></td>
                                    <td class="date-cellule"><span class="hidden"><fmt:formatDate value="${tr.date_depart}" pattern="yyyy-MM-dd" /></span><fmt:formatDate value="${tr.date_depart}" pattern="dd/MM/yyyy" /></td>
                                    <td class="hidden-xs hidden-sm hidden-md"><c:out value="${tr.lieu}" /></td>
                                    <td class="hidden-xs hidden-sm hidden-md">${tr.distance} km</td>
                                    <td>${tr.nb_places}</td>
                                    <td><span class="hidden">${tr.etat == 'accepter' ? 2 : (tr.etat == 'annuler' ? 3 : 1)}</span><%@ include file="inc/etiquette-trajet.jspf" %></td>
                                    <td class="actions">
                                        <c:if test="${tr.etat != 'accepter'}">
                                            <a class="btn btn-success btn-xs" href="validerTr.html?id=${tr.id}" title="Valider"><i class="fa fa-check"></i><span class="btn-libelle"> Valider</span></a>
                                        </c:if>
                                        <c:if test="${tr.etat != 'annuler'}">
                                            <a class="btn btn-danger btn-xs" href="annulerTr.html?id=${tr.id}" data-confirm="Annuler le trajet ${routeTr} ? Il ne sera plus proposé aux voyageurs." data-confirm-bouton="Annuler le trajet" title="Annuler"><i class="fa fa-ban"></i><span class="btn-libelle"> Annuler</span></a>
                                        </c:if>
                                    </td>
                                </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
<%@ include file="inc/admin-bas.jspf" %>
