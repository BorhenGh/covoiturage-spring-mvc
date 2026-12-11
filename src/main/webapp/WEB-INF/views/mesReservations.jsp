<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="titrePage" value="Mes réservations" />
<c:set var="espace" value="voyageur" />
<c:set var="menu" value="reservations" />
<%@ include file="inc/membre-haut.jspf" %>
        <div class="barre-actions">
            <a class="btn btn-primary" href="AccueilV.html"><i class="fa fa-search"></i> Rechercher un trajet</a>
        </div>
        <div class="panel panel-default">
            <div class="panel-heading"><i class="fa fa-ticket"></i> Mes demandes de réservation <span class="badge">${fn:length(listR)}</span></div>
            <div class="panel-body">
                <c:choose>
                    <c:when test="${empty listR}">
                        <div class="etat-vide">
                            <i class="fa fa-ticket"></i>
                            <p>Vous n'avez pas encore de réservation.</p>
                            <a class="btn btn-primary" href="AccueilV.html"><i class="fa fa-search"></i> Trouver un trajet</a>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <table class="table table-striped table-bordered table-hover js-datatable" data-tri-colonne="1" data-tri-sens="desc">
                            <thead>
                                <tr>
                                    <th>Trajet</th>
                                    <th>Départ</th>
                                    <th>Conducteur</th>
                                    <th>Rendez-vous</th>
                                    <th class="hidden-xs">Demandée le</th>
                                    <th>Statut</th>
                                    <th class="no-sort">Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${listR}" var="r">
                                <c:set var="routeTr"><c:out value="${r.trajet.lieu_depart} → ${r.trajet.lieu_arrivee}" /></c:set>
                                <tr>
                                    <td class="trajet-ligne"><c:out value="${r.trajet.lieu_depart}" /> <i class="fa fa-long-arrow-right"></i> <c:out value="${r.trajet.lieu_arrivee}" /></td>
                                    <td class="date-cellule"><span class="hidden"><fmt:formatDate value="${r.trajet.date_depart}" pattern="yyyy-MM-dd" /></span><fmt:formatDate value="${r.trajet.date_depart}" pattern="dd/MM/yyyy" /></td>
                                    <td><c:out value="${r.trajet.conducteur.prenom} ${r.trajet.conducteur.nom}" /></td>
                                    <td><c:out value="${r.trajet.lieu}" /></td>
                                    <td class="date-cellule hidden-xs"><span class="hidden"><fmt:formatDate value="${r.date_reserv}" pattern="yyyy-MM-dd HH:mm" /></span><fmt:formatDate value="${r.date_reserv}" pattern="dd/MM/yyyy" /></td>
                                    <td>
                                        <%@ include file="inc/etiquette-reservation.jspf" %>
                                        <c:if test="${r.trajet.etat == 'annuler'}"><br><span class="label label-default">Trajet annulé</span></c:if>
                                    </td>
                                    <td class="actions">
                                        <c:choose>
                                            <c:when test="${r.etat == 'refusee'}">
                                                <a class="btn btn-default btn-xs" href="annulerReservation.html?id=${r.id}" data-confirm="Retirer cette demande refusée de votre liste ?" data-confirm-bouton="Retirer" data-confirm-classe="btn-primary" title="Retirer"><i class="fa fa-times"></i><span class="btn-libelle"> Retirer</span></a>
                                            </c:when>
                                            <c:otherwise>
                                                <a class="btn btn-danger btn-xs" href="annulerReservation.html?id=${r.id}" data-confirm="Annuler votre réservation pour ${routeTr} ? La place sera rendue au conducteur." data-confirm-bouton="Annuler la réservation" title="Annuler"><i class="fa fa-ban"></i><span class="btn-libelle"> Annuler</span></a>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
<%@ include file="inc/membre-bas.jspf" %>
