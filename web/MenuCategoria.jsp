<%-- 
    Document   : MenuCategoria
    Created on : 16/06/2023, 06:01:06 PM
    Author     : diego
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <link href="css/adminlte.min.css" rel="stylesheet" type="text/css"/>
        <style>
           body{      
       background: url(img/fondopa.jpg)no-repeat center center fixed ;
       background-size: cover;
       
           } 
        </style>
    </head>
    <body>
        <nav class="navbar navbar-expand-lg navbar navbar-dark bg-dark">
  <div class="container-fluid">
      <img src="img/LogoGoGamer.png" alt="10px" style="width: 80px; height: 62px" />
    
    
    <img src="img/logoinicio.png" alt=""/>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
      <span class="navbar-toggler-icon"></span>
    </button>
    
    <div class="collapse navbar-collapse" id="navbarnav">
      <ul class="navbar-nav">
        <li class="nav-item">
            <a class="nav-link" aria-current="page" href="/pyGoGamer/Inicio.jsp">Inicio</a>
        </li>  
          
        <li class="nav-item">
            <a class="nav-link" aria-current="page" href="/pyGoGamer/Categoria.jsp">Categorias</a>
        </li>
        <li class="nav-item">
          <a class="nav-link" href="/pyGoGamer/regCategoria.jsp">Registrar Categoria</a>
        </li>

      </ul>
    </div>
  </div>
</nav>       
    </body>
</html>
