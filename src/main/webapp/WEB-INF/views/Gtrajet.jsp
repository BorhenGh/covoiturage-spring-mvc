<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="titrePage" value="Mes trajets" />
<c:set var="espace" value="conducteur" />
<c:set var="menu" value="trajets" />
<%@ include file="inc/membre-haut.jspf" %>
        <div class="barre-actions">
            <a class="btn btn-primary" href="ajouterTr.html"><i class="fa fa-plus-circle"></i> Publier un trajet</a>
        </div>
        <div class="panel panel-default">
            <div class="panel-heading"><i class="fa fa-road"></i> Trajets que j'ai publiés <span class="badge">${fn:length(listT)}</span></div>
            <div class="panel-body">
                <c:choose>
                    <c:when test="${empty listT}">
                        <div class="etat-vide">
                            <i class="fa fa-road"></i>
                            <p>Vous n'avez publié aucun trajet pour le moment.</p>
                            <a class="btn btn-primary" href="ajouterTr.html"><i class="fa fa-plus-circle"></i> Publier mon premier trajet</a>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <table class="table table-striped table-bordered table-hover js-datatable" data-tri-colonne="1" data-tri-sens="desc">
                            <thead>
                                <tr>
                                    <th>Trajet</th>
                                    <th>Départ</th>
                                    <th class="hidden-xs hidden-sm">Arrivée</th>
                                    <th class="hidden-xs hidden-sm">Rendez-vous</th>
                                    <th class="hidden-xs hidden-sm">Distance</th>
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
                                    <td class="date-cellule"><span class="hidden"><fmt:formatDate value="${tr.date_depart}" pattern="yyyy-MM-dd" /></span><fmt:formatDate value="${tr.date_depart}" pattern="dd/MM/yyyy" /></td>
                                    <td class="date-cellule hidden-xs hidden-sm"><fmt:formatDate value="${tr.date_arrivee}" pattern="dd/MM/yyyy" /></td>
                                    <td class="hidden-xs hidden-sm"><c:out value="${tr.lieu}" /></td>
                                    <td class="hidden-xs hidden-sm">${tr.distance} km</td>
                                    <td>${tr.nb_places}</td>
                                    <td><%@ include file="inc/etiquette-trajet.jspf" %></td>
                                    <td class="actions">
                                        <a class="btn btn-default btn-xs" href="modifierTr.html?id=${tr.id}" title="Modifier"><i class="fa fa-pencil"></i><span class="btn-libelle"> Modifier</span></a>
                                        <a class="btn btn-danger btn-xs" href="supprimerTr.html?id=${tr.id}" data-confirm="Supprimer le trajet ${routeTr} ? Les réservations de ce trajet seront aussi supprimées." data-confirm-bouton="Supprimer" title="Supprimer"><i class="fa fa-trash-o"></i><span class="btn-libelle"> Supprimer</span></a>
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
