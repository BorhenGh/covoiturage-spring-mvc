
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="f"%><html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1" />
    <meta name="description" content="" />
    <meta name="author" content="" />
    <!--[if IE]>
    
        <meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1">
        <![endif]-->
    <title>Formulaire Conducteur</title>
    <!-- BOOTSTRAP CORE STYLE  -->
    <link href="resources/t2/assets/css/bootstrap.css" rel="stylesheet" />
    <!-- FONT AWESOME ICONS  -->
    <link href="resources/t2/assets/css/font-awesome.css" rel="stylesheet" />
    <!-- CUSTOM STYLE  -->
    <link href="resources/t2/assets/css/style.css" rel="stylesheet" />
     <!-- HTML5 Shiv and Respond.js for IE8 support of HTML5 elements and media queries -->
    <!-- WARNING: Respond.js doesn't work if you view the page via file:// -->
    <!--[if lt IE 9]>
        <script src="https://oss.maxcdn.com/libs/html5shiv/3.7.0/html5shiv.js"></script>
        <script src="https://oss.maxcdn.com/libs/respond.js/1.4.2/respond.min.js"></script>
    <![endif]-->
</head>
<body>
    <header>
       
       
    </header>
    <!-- HEADER END-->
    <div class="navbar navbar-inverse set-radius-zero">
        <div class="container">
            <div class="navbar-header">
              
               

            </div>

            <div class="left-div">
                <div class="user-settings-wrapper">
                    <ul class="nav">

                        <li class="dropdown">
                       
                         
                            <div class="dropdown-menu dropdown-settings">
                                <div class="media">
                                    <a class="media-left" href="#">
                                        <img src="resources/t2/assets/img/64-64.jpg" alt="" class="img-rounded" />
                                    </a>
                                    <div class="media-body">
                                        <h4 class="media-heading">Jhon Deo Alex </h4>
                                        <h5>Developer & Designer</h5>

                                    </div>
                                </div>
                                <hr />
                                <h5><strong>Personal Bio : </strong></h5>
                                Anim pariatur cliche reprehen derit.
                                <hr />
                                <a href="#" class="btn btn-info btn-sm">Full Profile</a>&nbsp; <a href="login.html" class="btn btn-danger btn-sm">Logout</a>

                            </div>
                        </li>


                    </ul>
                </div>
            </div>
        </div>
    </div>
    <!-- LOGO HEADER END-->
    <section class="menu-section">
        <div class="container">
            <div class="row">
                <div class="col-md-12">
                
        </div>
    </section>
    <!-- MENU SECTION END-->
    <div class="content-wrapper">
        <div class="container">
              <div class="row">
                    <div class="col-md-12">
                        <h1 class="page-head-line">Inscription </h1>
                    </div>
                </div>
                <div class="row">
                    <div class="col-md-6">
                        <div class="panel panel-default">
                        <div class="panel-heading">
                          Formulaire:
                        </div>
                        <div class="panel-body">
              
                               <f:form role="form"   action="insertT.html"  method="post" modelAttribute="t" >
                                    
                       <div class="form-group">
    <label for="exampleInputEmail1">Id</label>
    <input type="number" class="form-control"  value="${iddd}" name="t.id" id="exampleInputEmail1" placeholder="" />
     <label for="exampleInputEmail1">Date_depart:</label>
    <input type="date" class="form-control"  name="date_depart" id="exampleInputEmail1" placeholder="Entrer votre date" />
  </div>
  <div class="form-group">
    <label for="exampleInputEmail1">Date_d'arrivee:</label>
    <input type="date" class="form-control" name="date_arrivee" id="exampleInputEmail1" placeholder="exple:xxxxxx@mail.com " />
  </div>
  <div class="form-group">
    <label for="exampleInputPassword1">Distance:</label>
    <input type="number" class="form-control" name="distance" id="exampleInputPassword1" placeholder="Entrer votre login" />
  </div>
  
  <div class="form-group">
    <label for="exampleInputPassword1">Titre:</label>
    <input type="text" class="form-control" name="titre" id="exampleInputPassword1" placeholder="Entrer votre mots de passe" />
  </div>
   <div class="form-group">
    <label for="exampleInputPassword1">Lieu:</label>
    <input type="text" class="form-control"  name="lieu"  id="exampleInputPassword1"placeholder="Entrer votre mots de passe" />
  </div>
   <div class="form-group">
    <label for="exampleInputPassword1">Lieu_depart:</label>
    <input type="text" class="form-control" name=" lieu_depart" id="exampleInputPassword1" placeholder="Entrer votre mots de passe" />
  </div>
   <div class="form-group">
    <label for="exampleInputPassword1">Lieu_d'arrivee:</label>
    <input type="text" class="form-control"  name="lieu_arrivee" id="exampleInputPassword1" placeholder="Entrer votre mots de passe" />
  </div>
   <div class="form-group">
    <label for="exampleInputPassword1">desc_trajet:</label>
    <input type="text" class="form-control" name="desc_trajet" id="exampleInputPassword1" placeholder="Entrer votre mots de passe" />
  </div>
   <div class="form-group">
    <label for="exampleInputPassword1">Etat:</label>
    <input type="text" class="form-control" name="etat" id="exampleInputPassword1" placeholder="Entrer votre mots de passe" />
  </div>
   <button class="btn btn-lg btn-success btn-small">Ajouter</button>
</f:form>

    <!-- FOOTER SECTION END-->
    <!-- JAVASCRIPT AT THE BOTTOM TO REDUCE THE LOADING TIME  -->
    <!-- CORE JQUERY SCRIPTS -->
    <script src="resources/t2/assets/js/jquery-1.11.1.js"></script>
    <!-- BOOTSTRAP SCRIPTS  -->
    <script src="resources/t2/assets/js/bootstrap.js"></script>
</body>
</html>
