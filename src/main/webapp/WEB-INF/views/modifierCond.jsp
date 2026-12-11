<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="titrePage" value="Modifier un conducteur" />
<c:set var="menu" value="conducteurs" />
<c:set var="inscription" value="${false}" />
<%@ include file="inc/admin-haut.jspf" %>
        <div class="row">
            <div class="col-lg-9">
                <div class="panel panel-default">
                    <div class="panel-heading"><i class="fa fa-pencil"></i> Compte conducteur : <c:out value="${utilisateur.prenom} ${utilisateur.nom}" /></div>
                    <div class="panel-body">
                        <form action="updateCond.html" method="post" class="js-valider">
                            <input type="hidden" name="id" value="${utilisateur.id}">
                            <%@ include file="inc/champs-utilisateur.jspf" %>
                            <div class="formulaire-pied">
                                <button type="submit" class="btn btn-primary"><i class="fa fa-check"></i> Enregistrer</button>
                                <a class="btn btn-default" href="CompteConducteur.html">Annuler</a>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
<%@ include file="inc/admin-bas.jspf" %>
