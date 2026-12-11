<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- Profil du conducteur connecté (remplace l'ancienne vue « modifiertr » qui n'existait pas) --%>
<c:set var="titrePage" value="Mon profil" />
<c:set var="espace" value="conducteur" />
<c:set var="menu" value="profil" />
<c:set var="inscription" value="${false}" />
<%@ include file="inc/membre-haut.jspf" %>
        <div class="row">
            <div class="col-md-9">
                <div class="panel panel-default">
                    <div class="panel-heading"><i class="fa fa-user"></i> Mes informations</div>
                    <div class="panel-body">
                        <form action="updateProfilC.html" method="post" class="js-valider">
                            <%@ include file="inc/champs-utilisateur.jspf" %>
                            <div class="formulaire-pied">
                                <button type="submit" class="btn btn-primary"><i class="fa fa-check"></i> Enregistrer</button>
                                <a class="btn btn-default" href="AccueilC.html">Annuler</a>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
<%@ include file="inc/membre-bas.jspf" %>
