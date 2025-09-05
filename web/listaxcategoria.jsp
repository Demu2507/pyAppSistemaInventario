<%-- 
    Document   : listaxcategoria
    Created on : 30/06/2023, 12:37:19 PM
    Author     : diego
--%>

<%@page import="modelo.Producto"%>
<%@page import="dao.NCategoria"%>
<%@page import="modelo.CategoriaPro"%>
<%@page import="dao.NProducto"%>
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
           #tablapro{
               text-align:center; 
               background-color: white; font-size: 13px
                 
           }
             #trcab{
                   text-align: center;
                   
               }
        </style>
    </head>
    <body>
        
         <jsp:include page="nav.jsp"></jsp:include>
        <%
            NCategoria objc=new NCategoria();
            NProducto obj=new NProducto();
            String codc="";
            if(request.getParameter("cbc")!=null)
            codc=request.getParameter("cbc");
         %>   
    <center>
        <BR>
       <div class="col-md-3">   
         <form>
        <div class="form-group">
            <label class="control-label">CATEGORIA</label>
            <select class="form-control" name="cbc" onchange="submit()">
                <option>Elegir</option>
                <%
                 for(CategoriaPro x:objc.lisCategoria()){
                 if(x.getCodcat().equals(codc)){
                out.print("<option value="+x.getCodcat()+" selected>"+x.getCat());
                 }else
                 out.print("<option value="+x.getCodcat()+">"+x.getCat());
                  }                  
                %>    
            </select>
        </div>   
        </form>
        </div>       
    
            
            <div class="col-md-9">
            <table class="table table-hover bg-white">
                <thead>
                    <tr class="bg-dark text-white"><th>COD<th>BARRA<th>PRODUCTO<th>MARCA<th>PRECIO<th>ESTADO 
                </thead>    
           <%
              
              for(Producto x:obj.lisProductoxcate(codc)){
              out.print("<tr><td>"+x.getCodpro()+"<td>"+x.getBarrapro()+"<td>"+x.getNomproducto()+"<td>"+x.getMarcap()+"<td>$"+x.getPrecio()+"<td>"+x.getEstadopro());
              
               }
            %>
            
            </table>     
         </div>
         </center>
       
    </body>
</html>
