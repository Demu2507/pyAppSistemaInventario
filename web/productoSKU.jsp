<%-- 
    Document   : ProductoStock
    Created on : 02/06/2023, 08:44:25 PM
    Author     : diego
--%>

<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page import="dao.NProducto"%>
<%@page import="modelo.ProductoSKU"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <style>
           body{     
            
       background: url(img/fondopa.jpg)no-repeat center center fixed ;
       background-size: cover;
           } 
           </style>
    </head>
    <body>
       
        <%
            List<ProductoSKU> lista=(ArrayList)request.getAttribute("dato");

         %>
        <jsp:include page="nav.jsp"></jsp:include>

    <center>
        <div class="col-md-9">
       
            <h1 style="padding-left: auto; text-align:  center;">STOCK de Productos</h1>
            
            <button type="button" class="btn btn-primary" onclick="history.back()">Regresar</button>
            <br>
            <br>
        <table class="table table-hover table-bordered" style=" background-color: white; font-size: 13px; text-align: justify">
  
            <thead class="table-dark" style="border-radius: 10px;">
                <tr id="trcab"><th>SKU<th>CODPRO<th>N°BARRA<th>PRODUCTO<th>MARCA<th>PRECIO<th>ESTADO<th>LOCAL<th>GARANTIA</tr>
            
            </thead> 
            
            <%
                for(ProductoSKU x: lista){
                    out.print("<tr><td>"+x.getSkupro()+"<td>"+x.getCodprod()+"<td>"+x.getBarraproducto()+"<td>"+x.getNompro()+"<td>"+x.getMarcap()+"<td>"+"$"+x.getPreciopro()+"<td>"+x.getEstado()+"<td>"+x.getLocal()+"<td>");
               %>
               <a href="controlproducto?opc=7&cod=<%=x.getSkupro()%>"><img src="img/botonenvia.png" height="58"width="57" class="center-block"></a>
              
               <%
                }
                %>
        </table>
    </body>
</html>
