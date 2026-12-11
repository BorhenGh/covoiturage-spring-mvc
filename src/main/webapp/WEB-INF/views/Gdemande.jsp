<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%-- Demandes de réservation reçues sur les trajets du conducteur connecté --%>
<c:set var="titrePage" value="Demandes de réservation" />
<c:set var="espace" value="conducteur" />
<c:set var="menu" value="demandes" />
<%@ include file="inc/membre-haut.jspf" %>
        <p class="page-sous-titre">Acceptez ou refusez les demandes des voyageurs. Une demande refusée libère la place.</p>
        <div class="panel panel-default">
            <div class="panel-heading"><i class="fa fa-inbox"></i> Demandes reçues <span class="badge">${fn:length(listR)}</span></div>
            <div class="panel-body">
                <c:choose>
                    <c:when test="${empty listR}">
                        <div class="etat-vide"><i class="fa fa-inbox"></i><p>Aucune demande de réservation pour le moment.</p></div>
                    </c:when>
                    <c:otherwise>
                        <table class="table table-striped table-bordered table-hover js-datatable" data-tri-colonne="5">
                            <thead>
                                <tr>
                                    <th>Voyageur</th>
                                    <th>Trajet</th>
                                    <th>Départ</th>
                                    <th>Demandée le</th>
                                    <th class="hidden-xs hidden-sm">Message</th>
                                    <th>Statut</th>
                                    <th class="no-sort">Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${listR}" var="r">
                                <c:set var="nomV"><c:out value="${r.voyageur.prenom} ${r.voyageur.nom}" /></c:set>
                                <c:set var="routeTr"><c:out value="${r.trajet.lieu_depart} → ${r.trajet.lieu_arrivee}" /></c:set>
                                <tr>
                                    <td><span class="avatar avatar-sm avatar-bleu"><c:out value="${fn:substring(r.voyageur.prenom, 0, 1)}${fn:substring(r.voyageur.nom, 0, 1)}" /></span>${nomV}</td>
                                    <td class="trajet-ligne"><c:out value="${r.trajet.lieu_depart}" /> <i class="fa fa-long-arrow-right"></i> <c:out value="${r.trajet.lieu_arrivee}" /></td>
                                    <td class="date-cellule"><span class="hidden"><fmt:formatDate value="${r.trajet.date_depart}" pattern="yyyy-MM-dd" /></span><fmt:formatDate value="${r.trajet.date_depart}" pattern="dd/MM/yyyy" /></td>
                                    <td class="date-cellule"><span class="hidden"><fmt:formatDate value="${r.date_reserv}" pattern="yyyy-MM-dd HH:mm" /></span><fmt:formatDate value="${r.date_reserv}" pattern="dd/MM/yyyy 'à' HH:mm" /></td>
                                    <td class="hidden-xs hidden-sm"><c:choose><c:when test="${empty r.contenu_reserv}"><span class="text-muted">—</span></c:when><c:otherwise><c:out value="${r.contenu_reserv}" /></c:otherwise></c:choose></td>
                                    <td><%@ include file="inc/etiquette-reservation.jspf" %></td>
                                    <td class="actions">
                                        <c:choose>
                                            <c:when test="${r.etat == 'en attente'}">
                                                <a class="btn btn-success btn-xs" href="accepterDemande.html?id=${r.id}" title="Accepter"><i class="fa fa-check"></i><span class="btn-libelle"> Accepter</span></a>
                                                <a class="btn btn-danger btn-xs" href="refuserDemande.html?id=${r.id}" data-confirm="Refuser la demande de réservation (${nomV}, ${routeTr}) ? La place sera de nouveau proposée aux voyageurs." data-confirm-bouton="Refuser" title="Refuser"><i class="fa fa-times"></i><span class="btn-libelle"> Refuser</span></a>
                                            </c:when>
                                            <c:otherwise><span class="text-muted">Réponse envoyée</span></c:otherwise>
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
