<%-- 
    Document   : MenuProducto
    Created on : 08/06/2023, 04:21:07 PM
    Author     : diego
--%>

<%@page import="dao.NProveedor"%>
<%@page import="modelo.Proveedor"%>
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
       
              
        
        <%NProveedor obj=new NProveedor();
        
        %>
        <jsp:include page="nav.jsp"></jsp:include>
    <div>
        
        </div>
    <center>
        <div class="col-md-8">
            <center>
                <br>
            <h1 style="padding-left: auto;
            text-indent: 70px;">Proveedores</h1>
            </center>
        <table class="table table-bordered" style="text-align:center; background-color: white; font-size: 13px">
            <thead style="background-color: black; border-radius: 5px">
                <tr class="bg-dark"><th>IDProveedor<th>RUC<th>Proveedor<th>PgWeb<th>Dirección<th>Telefono<th>Editar</tr>
            </thead>
            <%
                for(Proveedor x:obj.lisProveedor()){
                    out.print("<tr><td>"+x.getIdprov()+"<td>"+x.getRuc()+"<td>"+x.getNomprove()+"<td>"+x.getPgweb()+"<td>"+x.getDirección()+"<td>"+x.getTelefono()+"<td>");
               %>
               <a href="controlAlum?opc=1&cod=<%=x.getIdprov()%>"><image src="img/editpro.png" height="55"width="70"</a>
               <%
                }
                %>
        </table>
        </div>
        </center>
    </body>
</html>
