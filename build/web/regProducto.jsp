<%-- 
    Document   : regProducto
    Created on : 08/06/2023, 05:05:27 PM
    Author     : diego
--%>

<%@page import="dao.NProveedor"%>
<%@page import="modelo.Proveedor"%>
<%@page import="modelo.Marca"%>
<%@page import="dao.Nmarca"%>
<%@page import="modelo.CategoriaPro"%>
<%@page import="dao.NCategoria"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        
<link rel="stylesheet" href="css/bootstrap-theme.css">
<link rel="stylesheet" href="css/bootstrapValidator.css">

<script src="js/bootstrap.min.js"></script>
<script src="js/jquery-1.10.2.min.js"></script>
<script src="js/bootstrapValidator.js"></script>
<style>
           body{      
       background: url(img/fondopa.jpg)no-repeat center center fixed ;
       background-size: cover;
           }   
        </style>
        <title>JSP Page</title>
    </head>
    <body>
        <jsp:include page="nav.jsp"></jsp:include>
   
        <br>
    <center>
        <H2>Registro de Productos</H2>
        <div class="container col-md-4">
            <form id="form" action="controlproducto">
      <input type="hidden" name="opc" value="2">
      
      <div class="well">
          <div class="row">
            <div class="col-xs-6 col-sm-6 col-md-6">
        <div class="form-group"> 
        <label for="nompro">N° de Barra</label> 
        <input type="text" class="form-control" id="nrob" name="nroba" placeholder="N° Barra" tabindex="4">
        </div> 
            </div>
      
              <div class="col-xs-6 col-sm-6 col-md-6">
        <div class="form-group"> 
        <label for="nompro">Producto</label> 
        <input type="text" class="form-control" id="nompro" name="nompro" placeholder="Nombre" tabindex="4">
        </div> 
              </div>
          </div>
         
          <div class="row"> 
            <div class="col-xs-6 col-sm-6 col-md-6">   
      <div class="form-group">
				<label class="control-label" >Categoria</label>
                                <select class="form-control"id="cbcate" name="cbcate">
                                    <option>Elegir </option>   
                            <%
                                
                NCategoria obx=new NCategoria();
                 for(CategoriaPro x:obx.lisCategoria()){
                 out.print("<option value="+x.getCodcat()+">"+x.getCat());
                  }                 
                %>           
                  </select>
               </div>
            </div>
                  
      
                    
                      <div class="col-xs-6 col-sm-6 col-md-6">
               <div class="form-group">
				<label class="control-label" >Marca</label>
                                <select class="form-control" name="cbmar">
                                    <option>Elegir </option>   
                            <%
                                
                 Nmarca ob=new Nmarca();
                 for(Marca x:ob.lisMarca()){
                 out.print("<option value="+x.getIdmarca()+">"+x.getMarca());
                  }                  
                %>           
                  </select>
               </div>   
                      </div>
          </div>
                    <div class="col-xs-6 col-sm-6 col-md-6">
                   <div class="form-group">
				<label class="control-label" >Proveedor</label>
                                <select class="form-control" name="cbprove">
                                    <option>Elegir </option>   
                            <%
                                
                 NProveedor objp =new NProveedor();
                 for(Proveedor x:objp.lisProveedor()){
                 out.print("<option value="+x.getIdprov()+">"+x.getNomprove());
                  }                  
                %>           
                  </select>
               </div>  
                  
         </div>         
                    
      <div class="row"> 
            <div class="col-xs-6 col-sm-6 col-md-6">            
      <div class="form-group"> 
    <label for="Precio">Costo Ini</label> 
    <input type="text" class="form-control" id="precio" name="costoi" placeholder="Costo Inicial" tabindex="4"> 
  </div>
            </div>
  
    <div class="col-xs-6 col-sm-6 col-md-6">  
       <div class="form-group"> 
    <label for="Precio">Precio sin IGV</label> 
    <input type="text" class="form-control" id="precio" name="presinigv" placeholder="Precio Sin IGVx" tabindex="4"> 
  </div>
       
   </div> 
            
      </div>
     
   <div class="form-group">
        <label for="lang">Estado</label>
      <select name="estado" id="lang"class="form-control" text-align: center>
        <option value="ACTIVO">ACTIVO</option>
        <option value="INACTIVO">INACTIVO</option>
        
      </select>
  </div> 
      <center><button type="submit" class="btn btn-primary">Registrar Producto</button> </center>   
      </div>
                  </div> 
</form> 
                 
                   </body>
                  
      </center>
              
                  
    </body>
    <BR>
</html>
