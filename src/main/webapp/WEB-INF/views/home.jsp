<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="false" %>
<%-- Page d'accueil publique (gabarit Start Bootstrap « Business Frontpage ») --%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="utf-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <meta name="description" content="Covoiturage : les conducteurs publient leurs trajets, les voyageurs réservent une place.">
    <title>Covoiturage – Partagez vos trajets</title>
    <link rel="icon" type="image/svg+xml" href="resources/img/logo-covoit.svg">
    <link href="resources/t3/css/bootstrap.min.css" rel="stylesheet">
    <link href="resources/t2/assets/css/font-awesome.css" rel="stylesheet">
    <link href="resources/t3/css/business-frontpage.css" rel="stylesheet">
    <link href="resources/css/covoit.css" rel="stylesheet">
</head>
<body>

    <nav class="navbar navbar-inverse navbar-fixed-top covoit-navbar" role="navigation">
        <div class="container">
            <div class="navbar-header">
                <button type="button" class="navbar-toggle collapsed" data-toggle="collapse" data-target="#menu-accueil" aria-expanded="false">
                    <span class="sr-only">Afficher le menu</span>
                    <span class="icon-bar"></span>
                    <span class="icon-bar"></span>
                    <span class="icon-bar"></span>
                </button>
                <a class="navbar-brand covoit-brand" href="home.html"><img src="resources/img/logo-covoit.svg" alt=""> Covoiturage</a>
            </div>
            <div class="collapse navbar-collapse" id="menu-accueil">
                <ul class="nav navbar-nav navbar-right">
                    <li><a href="loginC.html"><i class="fa fa-car"></i> Espace conducteur</a></li>
                    <li><a href="loginV.html"><i class="fa fa-suitcase"></i> Espace voyageur</a></li>
                    <li><a href="login.html"><i class="fa fa-shield"></i> Administration</a></li>
                </ul>
            </div>
        </div>
    </nav>

    <header class="business-header covoit-hero">
        <div class="container">
            <h1>Partagez vos trajets en Tunisie</h1>
            <p class="lead">Les conducteurs publient leurs trajets, les voyageurs réservent une place, l'administrateur valide les comptes et les annonces.</p>
            <a class="btn btn-lg btn-default" href="loginV.html"><i class="fa fa-search"></i> Trouver un trajet</a>
            <a class="btn btn-lg btn-primary" href="loginC.html"><i class="fa fa-plus-circle"></i> Proposer un trajet</a>
        </div>
    </header>

    <div class="container">
        <h2 class="text-center section-titre">Choisissez votre espace</h2>
        <div class="row">
            <div class="col-sm-4">
                <div class="espace-carte">
                    <span class="espace-icone"><i class="fa fa-car"></i></span>
                    <h3>Conducteur</h3>
                    <p>Publiez vos trajets et répondez aux demandes de réservation.</p>
                    <a class="btn btn-primary" href="loginC.html">Se connecter</a>
                    <a class="btn btn-default" href="Sinscrire.html">S'inscrire</a>
                </div>
            </div>
            <div class="col-sm-4">
                <div class="espace-carte">
                    <span class="espace-icone orange"><i class="fa fa-suitcase"></i></span>
                    <h3>Voyageur</h3>
                    <p>Recherchez un trajet par ville et par date, puis réservez votre place.</p>
                    <a class="btn btn-primary" href="loginV.html">Se connecter</a>
                    <a class="btn btn-default" href="SinscrireV.html">S'inscrire</a>
                </div>
            </div>
            <div class="col-sm-4">
                <div class="espace-carte">
                    <span class="espace-icone nuit"><i class="fa fa-shield"></i></span>
                    <h3>Administrateur</h3>
                    <p>Validez les nouveaux comptes et les trajets avant leur publication.</p>
                    <a class="btn btn-primary" href="login.html">Se connecter</a>
                </div>
            </div>
        </div>

        <hr>

        <h2 class="text-center section-titre">Comment ça marche ?</h2>
        <div class="row">
            <div class="col-sm-4 etape">
                <span class="etape-numero">1</span>
                <h4>Le conducteur publie</h4>
                <p>Villes de départ et d'arrivée, date, point de rendez-vous et nombre de places libres.</p>
            </div>
            <div class="col-sm-4 etape">
                <span class="etape-numero">2</span>
                <h4>L'administrateur valide</h4>
                <p>Le trajet n'apparaît dans les recherches qu'après sa validation.</p>
            </div>
            <div class="col-sm-4 etape">
                <span class="etape-numero">3</span>
                <h4>Le voyageur réserve</h4>
                <p>Une place est retenue et le conducteur accepte ou refuse la demande.</p>
            </div>
        </div>
    </div>

    <footer class="covoit-footer">
        <div class="container">
            Covoiturage · prototype scolaire (Spring MVC, JSP, Bootstrap 3)
        </div>
    </footer>

    <script src="resources/t3/js/jquery.js"></script>
    <script src="resources/t3/js/bootstrap.min.js"></script>
</body>
</html>
