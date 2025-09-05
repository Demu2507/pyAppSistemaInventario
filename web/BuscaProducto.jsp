<%-- 
    Document   : BuscaProducto
    Created on : 13/06/2023, 08:05:07 PM
    Author     : diego
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
         <link href="css/adminlte.min.css" rel="stylesheet" type="text/css"/>
        <script src="js/jquery-1.10.2.min.js" type="text/javascript"></script>
        <script src="js/filtrar.js" type="text/javascript"></script>
        <script src="js/jquery-1.10.2.min.js" type="text/javascript"></script>
        <script src="js/cdn.datatables.net_1.13.4_js_jquery.dataTables.min.js" type="text/javascript"></script>
        <style>
           body{      
       background: url(img/fondopa.jpg)no-repeat center center fixed ;
       background-size: cover;
           }   
           
           #tablares{
               text-align:center; 
               background-color: white; font-size: 13px
           }
        </style>
    </head>
    <body>
          <jsp:include page="nav.jsp"></jsp:include>
          <center>
              <br>
         <h3>Buscar Producto</h3> 
         
         <div class="col-md-9">
        <div class="table table-hover"style="text-align: center">  
                       
         <input class="form-control" id="txtnom" name="busca" placeholder="Ingrese Producto">
    
            
         </div>  
        <div id="tablares"></div> 
        </div>
    </center>
    </body>
    <script>
    
    function pasaSeleccion(codpro,nompro){ 
        //window.alert(prec); 
      //  alert(prod); 
      
       location="controlproducto?opc=4&cod="+codpro;

      //  window.parent.recibeSeleccion(codp,prod,prec);        
    } 
    
    function pasaStock(codpro,nompro){ 
        //window.alert(prec); 
      //  alert(prod); 
      
       location="controlproducto?opc=10&cod="+codpro;

      //  window.parent.recibeSeleccion(codp,prod,prec);        
    } 
    </script>
</html>
