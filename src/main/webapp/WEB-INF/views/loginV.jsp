<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="titrePage" value="Connexion voyageur" />
<c:set var="espace" value="voyageur" />
<%@ include file="inc/public-haut.jspf" %>
        <div class="panel panel-default panel-connexion">
            <div class="panel-heading">
                <img src="resources/img/logo-covoit.svg" alt="">
                <h1>Espace voyageur</h1>
            </div>
            <div class="panel-body">
                <%@ include file="inc/alertes.jspf" %>
                <form action="SeConnecterV.html" method="post" class="js-valider">
                    <div class="form-group">
                        <label class="control-label" for="login">Login</label>
                        <input class="form-control" id="login" name="login" type="text" value="<c:out value='${loginSaisi}' />" required autofocus autocomplete="username" data-erreur="Saisissez votre login.">
                    </div>
                    <div class="form-group">
                        <label class="control-label" for="password">Mot de passe</label>
                        <input class="form-control" id="password" name="password" type="password" required autocomplete="current-password" data-erreur="Saisissez votre mot de passe.">
                    </div>
                    <button type="submit" class="btn btn-primary btn-lg btn-block"><i class="fa fa-sign-in"></i> Se connecter</button>
                </form>
                <p class="lien-bas">Pas encore de compte ? <a href="SinscrireV.html">Inscrivez-vous comme voyageur</a></p>
            </div>
        </div>
<%@ include file="inc/public-bas.jspf" %>
