<%-- 
    Document   : MenuProducto
    Created on : 08/06/2023, 04:21:07 PM
    Author     : diego
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="css/adminlte.min.css" rel="stylesheet" type="text/css"/>
        <title>JSP Page</title>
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
            <a class="nav-link" aria-current="page" href="/pyGoGamer/listaproducto.jsp">Listado Producto</a>
        </li>
        <li class="nav-item">
          <a class="nav-link" href="/pyGoGamer/BuscaProducto.jsp">Buscar Producto</a>
        </li>
        <li class="nav-item">
          <a class="nav-link" href="/pyGoGamer/regProducto.jsp">Registrar Producto</a>
        </li>
        <li class="nav-item">
          <a class="nav-link" href="/pyGoGamer/listaGarantia.jsp">P.Garantía</a>
        </li>
       
      </ul>
    </div>
      <a style="color: white" class="navbar-toggler"><span class="navbar-toggler-icon"></span></a>
            <div class="dropdown">
                <a style="color:white" href="#" class="nav-link dropdown-toggle" data-toggle="dropdown">Cerrar Sesion</a>
                <div class="dropdown-menu text-center">
                    <a><img src="img/psesion.png" height="80" width="80"></a><br>
                    <a>${user}</a>
                    
                    <div class="dropdown-divider"></div>
                    <a href="controlador?accion=Salir" class="dropdown-item">Salir</a>
                </div>
            </div>   
  </div>
</nav>       
    </body>
</html>
