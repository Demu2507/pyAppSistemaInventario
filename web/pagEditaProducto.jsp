<%-- 
    Document   : pagEditaProducto
    Created on : 16/06/2023, 12:05:04 PM
    Author     : diego
--%>

<%@page import="modelo.CategoriaPro"%>
<%@page import="dao.NCategoria"%>
<%@page import="modelo.Marca"%>
<%@page import="dao.Nmarca"%>
<%@page import="modelo.Proveedor"%>
<%@page import="dao.NProveedor"%>
<%@page import="modelo.Producto"%>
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
        <jsp:include page="nav.jsp"></jsp:include>
        <%
           Producto pe=(Producto)request.getAttribute("dato");     
           %>
            
    <center>
        <br>
        <h3>Modificar datos de producto</h3>  
  <form id="form" action="controlproducto" class="col-md-3"> 
      <input type="hidden" name="opc" value="5" style>
       <div class="form-group"> 
    <label for="numero">ID Producto</label> 
    <input type="text" style="text-align: center;"  class="form-control col-md-4" id="codp" name="codp" value="<%=pe.getCodpro()%>"readonly> 
  </div> 
  
  
  <div class="form-group"> 
    <label for="barra">N° de Barra</label> 
    <input type="text" class="form-control col-md-5" id="barra" name="barra" value="<%=pe.getBarrapro()%>"> 
  </div> 
  
  <div class="form-group"> 
    <label for="prodt">Producto</label> 
    <input type="text" class="form-control col-md-15" id="nomp" name="nomp" value="<%=pe.getNomproducto()%>"> 
  </div> 
  
  <div class="form-group">				
    <label class="control-label" >Proveedor</label>
        <select class="form-control col-md-7" name="cbprove">
        <option>Elegir </option>   
            <%
             NProveedor  obj3=new NProveedor();
             for(Proveedor x:obj3.lisProveedor()){
             if(pe.getIdprove().equals(x.getIdprov()))
             out.print("<option value="+x.getIdprov()+" selected>"+x.getNomprove());
             else
             out.print("<option value="+x.getIdprov()+">"+x.getNomprove());
              }                  
            %>          
    </select>
    </div>
    
<div class="form-group">				
    <label class="control-label" >Marca</label>
        <select class="form-control col-md-7" name="cbma">
        <option>Elegir </option>   
            <%
             Nmarca  obj2=new Nmarca();
             for(Marca x:obj2.lisMarca()){
             if(pe.getIdmarca().equals(x.getIdmarca()))
             out.print("<option value="+x.getIdmarca()+" selected>"+x.getMarca());
             else
             out.print("<option value="+x.getIdmarca()+">"+x.getMarca());
              }                  
            %>
    </select>
    </div>
   
    <div class="form-group"> 
    <label for="precio">Costo Ini</label> 
    <input type="text" style="text-align: center" class="form-control col-md-3" id="costoi" name="costoi" value="<%=pe.getCostoi()%>"> 
  </div> 
  
  <div class="form-group"> 
    <label for="precio">Precio Sin IGV</label> 
    <input type="text" style="text-align: center" class="form-control col-md-3" id="presinigv" name="presinigv" value="<%=pe.getPsigv()%>"> 
  </div> 
    
  <div class="form-group"> 
    
        <label for="lang">Estado</label>
      <select name="estado" style="text-align: center" id="estado" class="form-control col-md-5">
          <option>Elegir </option>
          <%
             
             if(pe.getEstadopro().equals("ACTIVO")){
                     
             out.print("<option value="+"ACTIVO"+" selected>"+"ACTIVO");
            %>
                    <option value="INACTIVO">INACTIVO</option>
                    <%
             }
              if(pe.getEstadopro().equals("INACTIVO")){
                     
             out.print("<option value="+"INACTIVO"+" selected>"+"INACTIVO");
              %>
                    <option value="ACTIVO">ACTIVO</option>
                    <%
             }
             
            %>
        
        
      </select>
  </div>  
  
 
<center><button type="submit" class="btn btn-primary">Guardar</button> </center>    
 
    
  </form>
    </center>
    <br>
    </body>
</html>
