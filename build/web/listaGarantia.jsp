<%-- 
    Document   : listaGarantia
    Created on : 23/06/2023, 03:41:46 PM
    Author     : diego
--%>

<%@page import="dao.NProducto"%>
<%@page import="modelo.ProductoSKU"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    
     <style>
           body{     
            
       background: url(img/fondopa.jpg)no-repeat center center fixed ;
       background-size: cover;
           } 
           </style>
    <body>
          <%NProducto ob=new NProducto();
        
        %>
        <jsp:include page="nav.jsp"></jsp:include>
         <center>
        <div class="col-md-9">
            <br>
            <h1 style="padding-left: auto;
            text-indent: 70px;">Productos En Garantía</h1>
            <br>
           
        <table id="tablapo" class="table table-hover table-bordered" style=" background-color: white; font-size: 13px; text-align: justify">
            
            <thead class="table-dark" style="border-radius: 10px;">
                <tr id="trcab"><th>SKU<th>Producto<th>Estado<th>DetallePro<th>Editar</tr>
            
            </thead> 
            
            <%
                for(ProductoSKU r:ob.lisGarantia()){
                    out.print("<tr><td>"+r.getSkupro()+"<td>"+r.getNompro()+"<td>"+r.getEstado()+"<td>"+r.getDetallepro()+"<td>");
               %>
               
                <a href="controlproducto?opc=4&cod=<%=r.getSkupro()%>"><img src="img/editpro.png" height="58"width="57" class="center-block"></a>
               
              
               <%
                }
                %>
        </table>
        </center>
    </body>
</html>
