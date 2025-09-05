<%-- 
    Document   : Proveedor
    Created on : 01/06/2023, 11:32:45 PM
    Author     : diego
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <link href="css/adminlte.min.css" rel="stylesheet" type="text/css"/>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <style>
            body{      
       background: url(img/fondopa.jpg)no-repeat center center fixed ;
       background-size: cover;
            #form{
                margin: 0 auto;
                width: 220px;
                #lblp{
                    text-align: left;
                    align-items: center;
                }
                #contenedor{
		width:100%;
		max-width:600px;
		padding:25px 50px 10px;
		border-width:1px;
		border-style:dashed dotted;
		border-color:blue red green orange;
		margin:0 auto;
                
                
            }
          
            
        </style>
        
        
        <title>Proveedoes</title>
    </head>
    <body>
        <jsp:include page="nav.jsp"></jsp:include>
        
    <center><h2>Registro Proveedor</h2>
    
  
    <form action="controlproveedor" class="credit-card-div" style="margin: auto; width: inherit">
    <div class="panel-heading"></div>
    
      <input type="hidden" name="opc" value="2">
    <div class="row-cols-5" id="contenedor">
        <div class="form-group" class="col-md-10"> 
    <label for="nomalum">N° RUC </label> 
    <input type="text" class="form-control" id="nomalum" name="ruc">
      
        
    <div class="form-group"> 
    <label id="lblp" for="rsocial">Razon Social</label> 
    <input type="text" class="form-control" id="rsocial" name="rsocial" > 
    </div>
    
    <div class="form-group"> 
    <label id="lblp" for="pgweb">Pag Web</label> 
    <input type="text" class="form-control" id="pgweb" name="pgweb" > 
    </div>
    
    <div class="form-group"> 
    <label id="lblp" for="dire">Dirección</label> 
    <input type="text" class="form-control" id="dire" name="dire" > 
    </div>
    
    <div class="form-group"> 
    <label id="lblp" for="tel">Telefono</label> 
    <input type="text" class="form-control" id="apealum" name="tel" > 
    </div>
           
</div>
    
    
    <div class="form-group"> 
    <label id="lblp" for="telef">Ingrese numero de telefono </label> 
    <input type="text" class="form-control" id="telef" name="telef"> 
    </div>
    <div class="form-group">
    <button type="submit" class="btn btn-primary" >Registrar Proveedor</button>
    </div>    
    
  </div>
    </form>           
    
    </center>
   
    </body>
</html>
