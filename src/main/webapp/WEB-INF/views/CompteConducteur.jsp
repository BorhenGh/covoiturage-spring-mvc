<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="titrePage" value="Comptes conducteurs" />
<c:set var="menu" value="conducteurs" />
<%@ include file="inc/admin-haut.jspf" %>
        <p class="page-sous-titre">Validez les nouvelles inscriptions, modifiez ou désactivez un compte.</p>
        <div class="panel panel-default">
            <div class="panel-heading"><i class="fa fa-car"></i> Conducteurs inscrits <span class="badge">${fn:length(listC)}</span></div>
            <div class="panel-body">
                <c:choose>
                    <c:when test="${empty listC}">
                        <div class="etat-vide"><i class="fa fa-car"></i><p>Aucun conducteur inscrit pour le moment.</p></div>
                    </c:when>
                    <c:otherwise>
                        <table class="table table-striped table-bordered table-hover js-datatable" data-tri-colonne="5">
                            <thead>
                                <tr>
                                    <th>Conducteur</th>
                                    <th class="hidden-xs hidden-sm hidden-md">Âge</th>
                                    <th class="hidden-xs hidden-sm hidden-md">CIN</th>
                                    <th>Ville</th>
                                    <th class="hidden-xs hidden-sm hidden-md">E-mail</th>
                                    <th>Statut</th>
                                    <th class="no-sort">Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${listC}" var="u">
                                <c:set var="nomU"><c:out value="${u.prenom} ${u.nom}" /></c:set>
                                <tr>
                                    <td class="cellule-personne"><span class="avatar avatar-sm"><c:out value="${fn:substring(u.prenom, 0, 1)}${fn:substring(u.nom, 0, 1)}" /></span><span class="personne-texte"><strong>${nomU}</strong><small><c:out value="${u.login}" /></small></span></td>
                                    <td class="hidden-xs hidden-sm hidden-md">${u.age}</td>
                                    <td class="hidden-xs hidden-sm hidden-md"><fmt:formatNumber value="${u.cin}" minIntegerDigits="8" groupingUsed="false" /></td>
                                    <td><c:out value="${u.ville}" /></td>
                                    <td class="hidden-xs hidden-sm hidden-md"><c:out value="${u.mail}" /></td>
                                    <td><%@ include file="inc/etiquette-compte.jspf" %></td>
                                    <td class="actions">
                                        <c:if test="${u.etat != 'valider'}">
                                            <c:set var="libelleValider" value="${u.etat == 'desactiver' ? 'Réactiver' : 'Valider'}" />
                                            <a class="btn btn-success btn-xs" href="validerCond.html?id=${u.id}" title="${libelleValider}"><i class="fa fa-check"></i><span class="btn-libelle"> ${libelleValider}</span></a>
                                        </c:if>
                                        <a class="btn btn-default btn-xs" href="modifierCond.html?id=${u.id}" title="Modifier"><i class="fa fa-pencil"></i><span class="sr-only">Modifier</span></a>
                                        <c:if test="${u.etat == 'valider'}">
                                            <a class="btn btn-warning btn-xs" href="desactiverCond.html?id=${u.id}" data-confirm="Désactiver le compte conducteur ${nomU} ? La connexion sera bloquée et ses trajets ne seront plus proposés. Vous pourrez réactiver le compte." data-confirm-bouton="Désactiver" data-confirm-classe="btn-warning" title="Désactiver"><i class="fa fa-ban"></i><span class="sr-only">Désactiver</span></a>
                                        </c:if>
                                        <a class="btn btn-danger btn-xs" href="annulerCond.html?id=${u.id}" data-confirm="Supprimer définitivement le compte conducteur ${nomU} ? Ses trajets et les réservations associées seront aussi supprimés." data-confirm-bouton="Supprimer" title="Supprimer"><i class="fa fa-trash-o"></i><span class="sr-only">Supprimer</span></a>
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
