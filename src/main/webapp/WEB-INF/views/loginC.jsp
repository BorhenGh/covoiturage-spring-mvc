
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
    <title>Esapce Conducteur</title>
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
        <div class="container">
         

            </div>
        </div>
    </header>
    <!-- HEADER END-->
    <div class="navbar navbar-inverse set-radius-zero">
        <div class="container">
            <div class="navbar-header">
                <button type="button" class="navbar-toggle" data-toggle="collapse" data-target=".navbar-collapse">
                    <span class="icon-bar"></span>
                    <span class="icon-bar"></span>
                    <span class="icon-bar"></span>
                </button>
                <h3>Interface  login Conducteur</h3>
            </div>

        
            </div>
        </div>
    <!-- LOGO HEADER END-->
   
    <!-- MENU SECTION END-->
    <div class="content-wrapper">
        <div class="container">
            <div class="row">
                <div class="col-md-12">
                    <h4 class="page-head-line">Please Login To Enter </h4>

                </div>

            </div>
            <div class="row">
                <div class="col-md-6">
                  
                    <br />
                    
                    <a href ="Sinscrire.html">S'inscrire</a>
                    &nbsp;OR&nbsp;
                   <button name="submit" type="submit" id="submitform" class="translate btn yellow btn-arrow btn-arrow-right btn-arrow-large-horiz btn-arrow-large-right-dark btn-large">Connectez vous a votre espace <span></span></button>
                    <hr />
                     <h3> Saisir votre coordonnées</h3>
                    <br />
                     <f:form role="form"   action="SeConnecterC.html"  method="post" modelAttribute="conduc" >
                            <fieldset>
                                <div class="form-group">
                     <label>Votre login : </label>
                        <input type="text" name="login" class="form-control" />
                        <label>Votre mot de passe :  </label>
                        <input type="password" name="password" class="form-control" />
                        <hr />
                         <div class="checkbox">
                                    <label>
                                        <input  type="checkbox" value="Remember Me">Remember Me
                                    </label>
                        <button type="submit" class="btnbig">Se connecter</button>
                </div>
                 </fieldset>
                        </f:form>
                    </div>
                </div>
            </div>
        </div>
    
        
    <!-- CONTENT-WRAPPER SECTION END-->
   
    <!-- FOOTER SECTION END-->
    <!-- JAVASCRIPT AT THE BOTTOM TO REDUCE THE LOADING TIME  -->
    <!-- CORE JQUERY SCRIPTS -->
    <script src="resources/t2/assets/js/jquery-1.11.1.js"></script>
    <!-- BOOTSTRAP SCRIPTS  -->
    <script src="resources/t2/assets/js/bootstrap.js"></script>
</body>
</html>
