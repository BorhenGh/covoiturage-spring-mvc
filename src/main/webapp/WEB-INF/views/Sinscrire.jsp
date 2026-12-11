<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- Inscription d'un conducteur (role = conducteur) ou d'un voyageur (role = voyageur) --%>
<c:set var="titrePage" value="${role == 'voyageur' ? 'Inscription voyageur' : 'Inscription conducteur'}" />
<c:set var="espace" value="${role}" />
<c:set var="inscription" value="${true}" />
<%@ include file="inc/public-haut.jspf" %>
        <div class="row">
            <div class="col-md-10 col-md-offset-1 col-lg-8 col-lg-offset-2">
                <h1 class="page-head-line"><c:out value="${titrePage}" /></h1>
                <div class="panel panel-default">
                    <div class="panel-heading"><i class="fa fa-user-plus"></i> Créer un compte <c:out value="${role}" /></div>
                    <div class="panel-body">
                        <p class="text-muted">Votre compte sera actif dès que l'administrateur l'aura validé. Les champs marqués d'un <span class="obligatoire text-danger">*</span> sont obligatoires.</p>
                        <%@ include file="inc/alertes.jspf" %>
                        <form action="${role == 'voyageur' ? 'inscrireV.html' : 'inscrireC.html'}" method="post" class="js-valider">
                            <%@ include file="inc/champs-utilisateur.jspf" %>
                            <div class="formulaire-pied">
                                <button type="submit" class="btn btn-primary"><i class="fa fa-check"></i> Créer mon compte</button>
                                <a class="btn btn-default" href="${role == 'voyageur' ? 'loginV.html' : 'loginC.html'}">J'ai déjà un compte</a>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
<%@ include file="inc/public-bas.jspf" %>
