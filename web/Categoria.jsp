
<%@page import="dao.NCategoria"%>
<%@page import="modelo.CategoriaPro"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="css/adminlte.min.css" rel="stylesheet" type="text/css"/>
        <title>Categoria</title>
        <style>
           body{      
       background: url(img/fondopa.jpg)no-repeat center center fixed ;
       background-size: cover;
       
           }   
        </style>
    </head>
    <body>
        <jsp:include page="MenuCategoria.jsp"></jsp:include>
        <%NCategoria obj=new NCategoria();
        %>
       
        <h2 style="text-align: center">Categorias Producto</h2>
        <div class="col-md-4" style="margin: 0 auto;">
        <table class="table table-bordered" style="text-align:center; background-color: white; border-radius: 10px; font-size: 13px">
            <thead>
                <tr class="bg-dark"><th>ID<th>Categoría<th>Acciones</tr>
            </thead>
            <%
                for(CategoriaPro x:obj.lisCategoria()){
                    out.print("<tr><td>"+x.getCodcat()+"<td>"+x.getCat()+"<td>");
               %>
               <a href="controlAlum?opc=1&cod=<%=x.getCodcat()%>"><image src="img/botoneditar.png" height="40"width="40"</a>
               
               <a href="controlAlum?opc=1&cod=<%=x.getCodcat()%>"><image src="img/botoneliminar.png" height="40"width="40"</a>
               
         
               <%
                }
                %>
        </table>    
        </div>
    </body>
</html>
