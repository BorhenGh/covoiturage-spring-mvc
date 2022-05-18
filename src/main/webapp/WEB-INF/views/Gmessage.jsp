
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
    <title>Free Responsive Admin Theme - ZONTAL</title>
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
   
        <div class="container">
            <div class="row">
                <div class="col-md-12">

                     <div class="table-responsive">
                                <table class="table table-striped table-bordered table-hover">
                                    <thead>
                                        <tr>
                                            <th>Id</th>
                                            <th>Titre</th>
                                            <th>Contenu</th>
                                            <th>date_envoi</th>
                                            <th>heure_envoi </th>
                                            <th>action</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                       
                                        <tr>
                                            <td></td>
                                            <td> </td>
                                            <td>
                                            </td>
                                            <td>
                                                <label class="label label-success"></label></td>
                                            <td></td>
                                             <td>   <button   class="btn btn-xs btn-danger"  >Supprimer le  message</button> </td>
                                               <td> </td>
                                             
                                        </tr>
                                       
                                    </tbody>
                                </table>
                            </div>
                </div>
               
                    <hr />
                     <div class="Envoyer Message">               
                <div class="panel panel-success">
                    <div class="panel-heading">
                      Envoyer un noveau message
                    </div>
                    <div class="panel-body">
                        
                        <label>Entrer Mail: </label>
                        <input type="text" class="form-control"placeholder="covoiturage@mail.com" />
                        <label>Enter Sujet :  </label>
                        <input type="text" class="form-control" />
                        <label>Enter Contenu de message : </label>
                        <textarea rows="9" class="form-control"></textarea>
                        <hr />
                        <a href="#" class="btn btn-warning"><span class="glyphicon glyphicon-envelope"></span> Envoyer Message </a>&nbsp;
      
                    </div>
                  
                </div>
                     </div>
                </div>
            </div>
         <!-- CONTENT-WRAPPER SECTION END-->
    <footer>
        <div class="container">
           
        </div>
    </footer>
    <!-- FOOTER SECTION END-->
    <!-- JAVASCRIPT AT THE BOTTOM TO REDUCE THE LOADING TIME  -->
    <!-- CORE JQUERY SCRIPTS -->
    <script src="resources/t2/assets/js/jquery-1.11.1.js"></script>
    <!-- BOOTSTRAP SCRIPTS  -->
    <script src="resources/t2/assets/js/bootstrap.js"></script>
</body>
</html>
