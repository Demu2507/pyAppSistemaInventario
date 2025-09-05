<%-- 
    Document   : pagEnvioGarantia
    Created on : 23/06/2023, 02:43:57 PM
    Author     : diego
--%>

<%@page import="modelo.ProductoSKU"%>
<%@page import="modelo.Producto"%>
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
        
        <jsp:include page="nav.jsp"></jsp:include>
        <%
           ProductoSKU pe=(ProductoSKU)request.getAttribute("dato");     
           %>
            
    <center>
        <br>
        <h3>Cambiar Estado de Producto</h3>  
  <form id="form" action="controlproducto" class="col-md-3"> 
      <input type="hidden" name="opc" value="8" style>
       <div class="form-group"> 
    <label for="numero">ID Producto</label> 
    <input type="text" style="text-align: center;"  class="form-control col-md-4" id="codp" name="codp" value="<%=pe.getSkupro()%>"readonly> 
  </div> 
  
  <div class="form-group"> 
    <label for="prodt">Producto</label> 
    <input type="text" class="form-control col-md-15" id="nomp" name="nomp" value="<%=pe.getNompro()%>"readonly> 
  </div> 
  
  <div class="form-group"> 
    
      
        <label for="lang">Estado</label>
      <select name="estado" style="" id="estado" class="form-control col-md-5">
          <option>Elegir </option>
          <%
             
             if(pe.getEstado().equals("DISPONIBLE")){
                     
             out.print("<option value="+"DISPONIBLE"+" selected>"+"DISPONIBLE");
            %>
                    <option value="GARANTIA">GARANTIA</option>
                    <%
             }
              if(pe.getEstado().equals("GARANTIA")){
                     
             out.print("<option value="+"GARANTIA"+" selected>"+"GARANTIA");
              %>
                    <option value="DISPONIBLE">DISPONIBLE</option>
                    <%
             }
             
            %>
      </select>
      
      
  </div>
      
      <div class="form-group"> 
    <label for="prodt">Detalle Pro</label> 
    <input type="text" class="form-control col-md-15" id="nomp" name="detalle" value="<%=pe.getDetallepro()%>"> 
  </div>
  
      
     
            <center><button type="submit" class="btn btn-primary">Registrar</button> </center> 
  </form>
    </body>
    
</html>
