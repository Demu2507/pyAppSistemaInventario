<%-- 
    Document   : Producto
    Created on : 01/06/2023, 11:32:55 PM
    Author     : diego
--%>

<%@page import="dao.NProducto"%>
<%@page import="modelo.Producto"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
       
       <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-9ndCyUaIbzAi2FUVXJi0CjmCapSmO7SnpJef0486qhLnuZ2cdeRhO02iuK6FUUVM" crossorigin="anonymous">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/twitter-bootstrap/5.2.0/css/bootstrap.min.css" />
        <link rel="stylesheet" href="https://cdn.datatables.net/1.13.4/css/dataTables.bootstrap5.min.css" />
        
        
        <style>
           body{     
            
       background: url(img/fondopa.jpg)no-repeat center center fixed ;
       background-size: cover;
           }   
           #tablapro{
               text-align:center; 
               background-color: white; font-size: 13px
                 
           }
             #trcab{
                   text-align: center;
                   
               }
        </style>
        <link href="css/adminlte.min.css" rel="stylesheet" type="text/css"/>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    
        
    </head>
    <body>
        
        
        <%NProducto obj1=new NProducto();
        
        %>
        <jsp:include page="nav.jsp"></jsp:include>
    <div>
        
        </div>
    <center>
        <div class="col-md-9">
       
            <h1 style="padding-left: auto;
            text-indent: 70px;">Productos</h1>
           
        <table id="tablapo" class="table table-hover table-bordered" style=" background-color: white; font-size: 13px; text-align: justify">
            
            <thead class="table-dark" style="border-radius: 10px;">
                <tr id="trcab"><th>COD<th>Barra<th>Producto<th>Marca<th>Precio<th>Estado<th>Editar<th>Stock</tr>
            
            </thead> 
            
            <%
                for(Producto x:obj1.lisProducto()){
                    out.print("<tr><td>"+x.getCodpro()+"<td>"+x.getBarrapro()+"<td>"+x.getNomproducto()+"<td>"+x.getMarcap()+"<td>"+"$"+x.getPrecio()+"<td>"+x.getEstadopro()+"<td>");
               %>
               
                <a href="controlproducto?opc=4&cod=<%=x.getCodpro()%>"><img src="img/editpro.png" height="58"width="57" class="center-block"></a>
                <td><a href="controlproducto?opc=6&cod=<%=x.getCodpro()%>"><img src="img/stocklogo.png" height="58"width="57" class="center-block"></a>
              
               <%
                }
                %>
        </table>
        </div>
        </center>
       
        

       <script type="text/javascript" src="https://code.jquery.com/jquery-3.5.1.js"></script>
        <script type="text/javascript" src="https://cdn.datatables.net/1.13.4/js/jquery.dataTables.min.js"></script>
        <script type="text/javascript" src="https://cdn.datatables.net/1.13.4/js/dataTables.bootstrap5.min.js "></script>
        <script type="text/javascript">
           $(document).ready(function () {
    $('#tablapo').DataTable({
        
        language: {
                    processing: "Tratamiento en curso...",
                    search: "Buscar&nbsp;:",
                    lengthMenu: "Agrupar de _MENU_ items",
                    info: "Mostrando del item _START_ al _END_ de un total de _TOTAL_ items",
                    infoEmpty: "No existen datos.",
                    infoFiltered: "(filtrado de _MAX_ elementos en total)",
                    infoPostFix: "",
                    loadingRecords: "Cargando...",
                    zeroRecords: "No se encontraron datos con tu busqueda",
                    emptyTable: "No hay datos disponibles en la tabla.",
                    paginate: {
                        first: "Primero",
                        previous: "Anterior",
                        next: "Siguiente",
                        last: "Ultimo"
                    },
                    aria: {
                        sortAscending: ": active para ordenar la columna en orden ascendente",
                        sortDescending: ": active para ordenar la columna en orden descendente"
                    }
                }   
        
    });
     
      
});
            
        </script>
    </body>
    <br>
</html>
