/*
 * Covoiturage : comportements communs à toutes les pages.
 * jQuery 1.11, Bootstrap 3, DataTables 1.10 et Morris (tableau de bord),
 * tous déjà présents dans le projet. Aucune autre bibliothèque.
 */
(function ($, window, document) {
    'use strict';

    var Covoit = window.Covoit = {};

    /* ---------- DataTables en français ---------- */

    Covoit.langueTableaux = {
        sProcessing: 'Traitement en cours…',
        sSearch: 'Rechercher :',
        sLengthMenu: 'Afficher _MENU_ lignes',
        sInfo: 'Lignes _START_ à _END_ sur _TOTAL_',
        sInfoEmpty: 'Aucune ligne',
        sInfoFiltered: '(filtrées sur _MAX_ au total)',
        sInfoPostFix: '',
        sLoadingRecords: 'Chargement…',
        sZeroRecords: 'Aucun résultat pour cette recherche.',
        sEmptyTable: 'Aucune donnée.',
        oPaginate: { sFirst: 'Premier', sPrevious: 'Précédent', sNext: 'Suivant', sLast: 'Dernier' },
        oAria: {
            sSortAscending: ' : trier par ordre croissant',
            sSortDescending: ' : trier par ordre décroissant'
        }
    };

    /* Tableaux marqués « js-datatable » : tri, recherche et pagination. */
    Covoit.initTableaux = function (contexte) {
        if (!$.fn.dataTable) {
            return;
        }
        $('table.js-datatable', contexte || document).each(function () {
            if ($.fn.dataTable.fnIsDataTable(this)) {
                return;
            }
            var $t = $(this);
            var colonne = parseInt($t.attr('data-tri-colonne') || '0', 10);
            $t.dataTable({
                sDom: "<'row'<'col-sm-6'l><'col-sm-6'f>r><'table-responsive't><'row'<'col-sm-5'i><'col-sm-7'p>>",
                oLanguage: Covoit.langueTableaux,
                aaSorting: [[colonne, $t.attr('data-tri-sens') || 'asc']],
                aoColumnDefs: [{ bSortable: false, aTargets: ['no-sort'] }],
                bAutoWidth: false, // largeurs laissées au navigateur : elles suivent la rotation de l'écran
                iDisplayLength: 10,
                aLengthMenu: [[10, 25, 50, -1], [10, 25, 50, 'Tout']]
            });
        });
    };

    /* ---------- confirmation avant une action (suppression, refus…) ---------- */

    Covoit.confirmer = function (message, options, siOui) {
        var $m = $('#modal-confirmation');
        if (!$m.length) {
            $m = $(
                '<div class="modal fade" id="modal-confirmation" tabindex="-1" role="dialog" aria-labelledby="modal-confirmation-titre">' +
                '<div class="modal-dialog" role="document"><div class="modal-content">' +
                '<div class="modal-header">' +
                '<button type="button" class="close" data-dismiss="modal" aria-label="Fermer"><span aria-hidden="true">&times;</span></button>' +
                '<h4 class="modal-title" id="modal-confirmation-titre"></h4></div>' +
                '<div class="modal-body"><p class="js-message"></p></div>' +
                '<div class="modal-footer">' +
                '<button type="button" class="btn btn-default js-non" data-dismiss="modal"></button>' +
                '<button type="button" class="btn js-oui"></button>' +
                '</div></div></div></div>'
            ).appendTo('body');
        }
        options = options || {};
        $m.find('.modal-title').text(options.titre || 'Confirmation');
        $m.find('.js-message').text(message);
        /* « Retour » et non « Annuler » : l'action confirmée est souvent elle-même une annulation */
        $m.find('.js-non').text(options.retour || 'Retour');
        $m.find('.js-oui')
            .attr('class', 'btn js-oui ' + (options.classe || 'btn-danger'))
            .text(options.bouton || 'Confirmer')
            .off('click')
            .on('click', function () {
                $m.one('hidden.bs.modal', siOui).modal('hide');
            });
        $m.modal('show');
    };

    /* Tout lien ou bouton avec data-confirm="…" demande une confirmation. */
    $(document).on('click', '[data-confirm]', function (e) {
        var $el = $(this);
        if ($el.data('confirme')) {
            return;
        }
        e.preventDefault();
        e.stopImmediatePropagation();
        Covoit.confirmer($el.attr('data-confirm'), {
            titre: $el.attr('data-confirm-titre'),
            bouton: $el.attr('data-confirm-bouton'),
            classe: $el.attr('data-confirm-classe'),
            retour: $el.attr('data-confirm-retour')
        }, function () {
            var href = $el.attr('href');
            if ($el.is('a') && href && href !== '#') {
                window.location.href = href;
                return;
            }
            $el.data('confirme', true);
            $el.trigger('click');
            $el.data('confirme', false);
        });
    });

    /* ---------- validation des formulaires (états Bootstrap 3) ---------- */

    function erreurChamp(champ) {
        var $c = $(champ);
        var valeur = $.trim($c.val() || '');
        var message = $c.attr('data-erreur') || 'Ce champ n’est pas valide.';
        var v = champ.validity;
        if (v && v.valueMissing) {
            return $c.attr('data-erreur-requis') || message;
        }
        if (v && !v.valid) {
            return message;
        }
        var egal = $c.attr('data-egal-a');
        if (egal && $c.val() !== $(egal).val()) {
            return $c.attr('data-erreur-egal') || message;
        }
        var different = $c.attr('data-different-de');
        if (different && valeur && valeur.toLowerCase() === $.trim($(different).val() || '').toLowerCase()) {
            return $c.attr('data-erreur-different') || message;
        }
        var apres = $c.attr('data-apres');
        if (apres && valeur && $(apres).val() && valeur < $(apres).val()) {
            return $c.attr('data-erreur-apres') || message;
        }
        return '';
    }

    Covoit.afficherErreur = function ($champ, message) {
        var $groupe = $champ.closest('.form-group');
        var $aide = $groupe.find('.help-block.js-erreur');
        if (!$aide.length) {
            $aide = $('<span class="help-block js-erreur"></span>').appendTo($groupe);
        }
        $groupe.toggleClass('has-error', !!message);
        $aide.text(message || '').toggle(!!message);
    };

    Covoit.validerFormulaire = function (form) {
        var premier = null;
        $(form).find('input, select, textarea').not('[type=hidden], [type=submit], [type=button]').each(function () {
            var message = erreurChamp(this);
            Covoit.afficherErreur($(this), message);
            if (message && !premier) {
                premier = this;
            }
        });
        if (premier) {
            premier.focus();
        }
        return !premier;
    };

    $(document).on('submit', 'form.js-valider', function (e) {
        if (!Covoit.validerFormulaire(this)) {
            e.preventDefault();
            e.stopImmediatePropagation();
        }
    });

    /* une fois corrigé, le champ repasse au vert sans attendre l'envoi */
    $(document).on('change', 'form.js-valider .has-error :input', function () {
        Covoit.afficherErreur($(this), erreurChamp(this));
    });

    /* ---------- tableau de bord : répartition des trajets ---------- */

    Covoit.grapheTrajets = function () {
        var $g = $('#graphe-trajets');
        if (!$g.length || !window.Morris) {
            return;
        }
        var parts = [
            { label: 'Validés', value: parseInt($g.attr('data-valides'), 10) || 0, couleur: '#16a085' },
            { label: 'En attente', value: parseInt($g.attr('data-attente'), 10) || 0, couleur: '#e67e22' },
            { label: 'Annulés', value: parseInt($g.attr('data-annules'), 10) || 0, couleur: '#c0392b' }
        ];
        var donnees = [], couleurs = [];
        $.each(parts, function (i, p) {
            if (p.value > 0) {
                donnees.push({ label: p.label, value: p.value });
                couleurs.push(p.couleur);
            }
        });
        $g.empty();
        if (!donnees.length) {
            $g.html('<div class="etat-vide"><i class="fa fa-pie-chart"></i>Aucun trajet publié pour le moment.</div>');
            return;
        }
        window.Morris.Donut({
            element: $g[0],
            data: donnees,
            colors: couleurs,
            formatter: function (y) { return y + (y > 1 ? ' trajets' : ' trajet'); }
        });
    };

    /* ---------- voyageur : fenêtre de réservation ---------- */

    $(document).on('show.bs.modal', '#modal-reservation', function (e) {
        var $b = $(e.relatedTarget);
        var $m = $(this);
        $m.find('input[name=id]').val($b.attr('data-id'));
        $m.find('.js-route').text($b.attr('data-route'));
        $m.find('.js-date').text($b.attr('data-date'));
        $m.find('.js-conducteur').text($b.attr('data-conducteur'));
        $m.find('textarea').val('');
    });

    /* ---------- tableau plus large que l'écran : une ligne le signale ---------- */

    Covoit.aideDefilement = function () {
        $('.table-responsive').each(function () {
            var $t = $(this);
            var $aide = $t.next('.aide-defilement');
            var deborde = this.scrollWidth > this.clientWidth + 1;
            if (deborde && !$aide.length) {
                $aide = $('<p class="aide-defilement"><i class="fa fa-arrows-h"></i>Faites glisser le tableau pour voir toutes les colonnes.</p>').insertAfter($t);
            }
            $aide.toggle(deborde);
        });
    };

    var minuteur = null;
    $(window).on('load', Covoit.aideDefilement); // après le chargement des polices
    $(window).on('resize', function () {
        window.clearTimeout(minuteur);
        minuteur = window.setTimeout(Covoit.aideDefilement, 150);
    });

    /* ---------- au chargement ---------- */

    $(function () {
        $('form.js-valider').attr('novalidate', 'novalidate');
        Covoit.initTableaux();
        Covoit.grapheTrajets();
        Covoit.aideDefilement();
    });

}(jQuery, window, document));
