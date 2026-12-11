<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%-- Publication (insertT) ou modification (updateTr) d'un trajet : même formulaire --%>
<c:set var="modeModif" value="${trajet.id > 0}" />
<c:set var="titrePage" value="${modeModif ? 'Modifier un trajet' : 'Publier un trajet'}" />
<c:set var="espace" value="conducteur" />
<c:set var="menu" value="${modeModif ? 'trajets' : 'publier'}" />
<jsp:useBean id="maintenant" class="java.util.Date" />
<fmt:formatDate var="aujourdhui" value="${maintenant}" pattern="yyyy-MM-dd" />
<%@ include file="inc/membre-haut.jspf" %>
        <div class="row">
            <div class="col-md-8">
                <div class="panel panel-default">
                    <div class="panel-heading"><i class="fa fa-road"></i> ${modeModif ? 'Informations du trajet' : 'Nouveau trajet'}</div>
                    <div class="panel-body">
                        <form action="${modeModif ? 'updateTr.html' : 'insertT.html'}" method="post" class="js-valider">
                            <c:if test="${modeModif}"><input type="hidden" name="id" value="${trajet.id}"></c:if>
                            <div class="row">
                                <div class="col-sm-6">
                                    <div class="form-group${not empty erreurs.lieu_depart ? ' has-error' : ''}">
                                        <label class="control-label" for="lieu_depart">Ville de départ <span class="obligatoire">*</span></label>
                                        <input type="text" class="form-control" id="lieu_depart" name="lieu_depart" list="villes" value="<c:out value='${trajet.lieu_depart}' />" required maxlength="60" placeholder="Ex. : Tunis" data-erreur="La ville de départ est obligatoire.">
                                        <c:if test="${not empty erreurs.lieu_depart}"><span class="help-block js-erreur"><c:out value="${erreurs.lieu_depart}" /></span></c:if>
                                    </div>
                                </div>
                                <div class="col-sm-6">
                                    <div class="form-group${not empty erreurs.lieu_arrivee ? ' has-error' : ''}">
                                        <label class="control-label" for="lieu_arrivee">Ville d'arrivée <span class="obligatoire">*</span></label>
                                        <input type="text" class="form-control" id="lieu_arrivee" name="lieu_arrivee" list="villes" value="<c:out value='${trajet.lieu_arrivee}' />" required maxlength="60" placeholder="Ex. : Sousse" data-different-de="#lieu_depart" data-erreur-requis="La ville d'arrivée est obligatoire." data-erreur="La ville d'arrivée doit être différente de la ville de départ.">
                                        <c:if test="${not empty erreurs.lieu_arrivee}"><span class="help-block js-erreur"><c:out value="${erreurs.lieu_arrivee}" /></span></c:if>
                                    </div>
                                </div>
                            </div>
                            <div class="row">
                                <div class="col-sm-6">
                                    <div class="form-group${not empty erreurs.date_depart ? ' has-error' : ''}">
                                        <label class="control-label" for="date_depart">Date de départ <span class="obligatoire">*</span></label>
                                        <input type="date" class="form-control" id="date_depart" name="date_depart" value="<fmt:formatDate value='${trajet.date_depart}' pattern='yyyy-MM-dd' />" min="${aujourdhui}" required data-erreur-requis="La date de départ est obligatoire." data-erreur="La date de départ ne peut pas être dans le passé.">
                                        <c:if test="${not empty erreurs.date_depart}"><span class="help-block js-erreur"><c:out value="${erreurs.date_depart}" /></span></c:if>
                                    </div>
                                </div>
                                <div class="col-sm-6">
                                    <div class="form-group${not empty erreurs.date_arrivee ? ' has-error' : ''}">
                                        <label class="control-label" for="date_arrivee">Date d'arrivée <span class="obligatoire">*</span></label>
                                        <input type="date" class="form-control" id="date_arrivee" name="date_arrivee" value="<fmt:formatDate value='${trajet.date_arrivee}' pattern='yyyy-MM-dd' />" min="${aujourdhui}" required data-apres="#date_depart" data-erreur-requis="La date d'arrivée est obligatoire." data-erreur="La date d'arrivée doit être après la date de départ.">
                                        <c:if test="${not empty erreurs.date_arrivee}"><span class="help-block js-erreur"><c:out value="${erreurs.date_arrivee}" /></span></c:if>
                                    </div>
                                </div>
                            </div>
                            <div class="row">
                                <div class="col-sm-6">
                                    <div class="form-group${not empty erreurs.distance ? ' has-error' : ''}">
                                        <label class="control-label" for="distance">Distance <span class="obligatoire">*</span></label>
                                        <div class="input-group">
                                            <input type="number" class="form-control" id="distance" name="distance" value="${trajet.distance > 0 ? trajet.distance : ''}" required min="1" max="2000" data-erreur="La distance doit être comprise entre 1 et 2000 km.">
                                            <span class="input-group-addon">km</span>
                                        </div>
                                        <c:if test="${not empty erreurs.distance}"><span class="help-block js-erreur"><c:out value="${erreurs.distance}" /></span></c:if>
                                    </div>
                                </div>
                                <div class="col-sm-6">
                                    <div class="form-group${not empty erreurs.nb_places ? ' has-error' : ''}">
                                        <label class="control-label" for="nb_places">Places libres <span class="obligatoire">*</span></label>
                                        <input type="number" class="form-control" id="nb_places" name="nb_places" value="${trajet.nb_places > 0 ? trajet.nb_places : ''}" required min="1" max="8" data-erreur="Le nombre de places doit être compris entre 1 et 8.">
                                        <c:if test="${not empty erreurs.nb_places}"><span class="help-block js-erreur"><c:out value="${erreurs.nb_places}" /></span></c:if>
                                    </div>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="control-label" for="lieu">Point de rendez-vous</label>
                                <input type="text" class="form-control" id="lieu" name="lieu" value="<c:out value='${trajet.lieu}' />" maxlength="120" placeholder="Ex. : devant la gare">
                            </div>
                            <div class="form-group${not empty erreurs.desc_trajet ? ' has-error' : ''}">
                                <label class="control-label" for="desc_trajet">Informations pour les voyageurs</label>
                                <textarea class="form-control" id="desc_trajet" name="desc_trajet" rows="3" maxlength="255" placeholder="Heure de départ, bagages, arrêts possibles…" data-erreur="La description ne doit pas dépasser 255 caractères."><c:out value="${trajet.desc_trajet}" /></textarea>
                                <c:if test="${not empty erreurs.desc_trajet}"><span class="help-block js-erreur"><c:out value="${erreurs.desc_trajet}" /></span></c:if>
                            </div>
                            <div class="formulaire-pied">
                                <button type="submit" class="btn btn-primary"><i class="fa fa-check"></i> ${modeModif ? 'Enregistrer' : 'Publier le trajet'}</button>
                                <a class="btn btn-default" href="Gtrajet.html">Annuler</a>
                            </div>
                        </form>
                        <datalist id="villes">
                            <option value="Tunis"><option value="Ariana"><option value="Ben Arous"><option value="La Marsa">
                            <option value="Bizerte"><option value="Béja"><option value="Jendouba"><option value="Tabarka">
                            <option value="Le Kef"><option value="Zaghouan"><option value="Nabeul"><option value="Hammamet">
                            <option value="Kélibia"><option value="Sousse"><option value="Monastir"><option value="Mahdia">
                            <option value="Kairouan"><option value="Sfax"><option value="Gabès"><option value="Médenine">
                            <option value="Djerba"><option value="Zarzis"><option value="Tataouine"><option value="Gafsa">
                            <option value="Tozeur"><option value="Kasserine"><option value="Sidi Bouzid"><option value="Kébili">
                        </datalist>
                    </div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="panel panel-default">
                    <div class="panel-heading"><i class="fa fa-info-circle"></i> Bon à savoir</div>
                    <div class="panel-body">
                        <ul class="list-unstyled">
                            <li><p><i class="fa fa-check text-vert"></i> Le trajet est proposé aux voyageurs après validation par l'administrateur.</p></li>
                            <li><p><i class="fa fa-check text-vert"></i> Chaque réservation retient une place ; vous l'acceptez ou la refusez dans « Demandes de réservation ».</p></li>
                            <li><p><i class="fa fa-check text-vert"></i> Si vous refusez une demande, la place redevient libre.</p></li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
<%@ include file="inc/membre-bas.jspf" %>
