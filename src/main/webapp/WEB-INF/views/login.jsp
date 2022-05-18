
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="f"%><html>

<html>

<head>
  <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Interface  login administrateur</title>
    <!-- Core CSS - Include with every page -->
    <link href="resources/assets/plugins/bootstrap/bootstrap.css" rel="stylesheet" />
    <link href="resources/assets/font-awesome/css/font-awesome.css" rel="stylesheet" />
    <link href="resources/assets/plugins/pace/pace-theme-big-counter.css" rel="stylesheet" />
   <link href="resources/assets/css/style.css" rel="stylesheet" />
      <link href="resources/assets/css/main-style.css" rel="stylesheet" />

</head>




<body class="body-Login-back">

    <div class="container">
       
            <div class="col-md-4 col-md-offset-4">
                <div class="login-panel panel panel-default">                  
                    <div class="panel-heading">
                        <h3 class="panel-title">Please Sign In</h3>
                    </div>
                    <div class="panel-body">
                    
                 
                    
                        <f:form role="form"   action="SeConnecter.html"  method="post" modelAttribute="admin" >
                            <fieldset>
                                <div class="form-group">
                                    <input class="form-control" placeholder="Login" name="login" type="text" >
                                </div>
                                <div class="form-group">
                                    <input class="form-control" placeholder="Password" name="password" type="password" >
                                </div>
                                <div class="checkbox">
                                    <label>
                                        <input  type="checkbox" value="Remember Me">Remember Me
                                    </label>
                                </div>
                                <!-- Change this to a button or input when using this as a form -->
                                <button class="btn btn-lg btn-success btn-block">Login</button>
                            </fieldset>
                        </f:form>
                    </div>
                </div>
            </div>
        </div>
    

     <!-- Core Scripts - Include with every page -->
    <script src="resources/assets/plugins/jquery-1.10.2.js"></script>
    <script src="resources/assets/plugins/bootstrap/bootstrap.min.js"></script>
    <script src="resources/assets/plugins/metisMenu/jquery.metisMenu.js"></script>

</body>

</html>
