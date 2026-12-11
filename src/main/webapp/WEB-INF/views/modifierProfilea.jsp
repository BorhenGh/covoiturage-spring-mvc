<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="titrePage" value="Mon profil" />
<c:set var="menu" value="profil" />
<%@ include file="inc/admin-haut.jspf" %>
        <div class="row">
            <div class="col-md-8 col-lg-6">
                <div class="panel panel-default">
                    <div class="panel-heading"><i class="fa fa-user"></i> Identifiants de connexion</div>
                    <div class="panel-body">
                        <form action="updateadmin.html" method="post" class="js-valider">
                            <div class="form-group">
                                <label class="control-label" for="login">Login <span class="obligatoire">*</span></label>
                                <input type="text" class="form-control" id="login" name="login" value="<c:out value='${adminConnecter.login}' />" required pattern=".{3,}" maxlength="40" autocomplete="username" data-erreur="Le login doit contenir au moins 3 caractères.">
                            </div>
                            <div class="form-group">
                                <label class="control-label" for="password">Nouveau mot de passe</label>
                                <input type="password" class="form-control" id="password" name="password" value="" pattern=".{6,}" autocomplete="new-password" data-erreur="Le mot de passe doit contenir au moins 6 caractères.">
                                <span class="help-block">Laissez vide pour garder le mot de passe actuel.</span>
                            </div>
                            <div class="formulaire-pied">
                                <button type="submit" class="btn btn-primary"><i class="fa fa-check"></i> Enregistrer</button>
                                <a class="btn btn-default" href="Accueil.html">Annuler</a>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
<%@ include file="inc/admin-bas.jspf" %>
