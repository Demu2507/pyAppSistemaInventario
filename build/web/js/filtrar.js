
$(document).ready(function () {  
   //cuando se escriba caracteres en la caja de texto  
    $(document).on('keyup','#txtnom',function(){ 
        let valor = $(this).val();  
             listado(valor);  
         
    });  
     
   function listado(consulta) {  
        opc = "3";  
        $.get("controlproducto", {opc, consulta}, (response) => {  
            const misDatos = JSON.parse(response);//recuperar la informacion q envio el controlador  
            let template = "";  
             console.log(misDatos);  
             
           template += `  
             <table class="table table-hover">  
                                    <thead class="text-white bg-dark">  
           
                                        <tr>  
                                            <th>Cod</th>  
                                            <th>Nro-Barra</th>  
                                            <th>Proveedor</th> 
                                            <th>Producto</th> 
                                            <th>Marca</th>
                                            <th>Precio</th>
                                            <th>Estado</th>
                                            <th>Editar</th>
                                            <th>Ver Stock</th>
                                           </tr>  
                                    </thead>  
                                    <tbody>`;    
            misDatos.forEach(midato => {  
                template += `  
                <tr>  
                <td>${midato.codpro}</td>  
                    <td>${midato.barrapro}</td>
                    <td>${midato.nomprove}</td>
                    <td>${midato.nomproducto}</td>
                    <td>${midato.marcap}</td> 
                    <td>${"$"+midato.precio}</td> 
                    <td>${midato.estadopro}</td> 
                   
                    <td><a href="javascript:pasaSeleccion('${midato.codpro}','${midato.nomproducto}');"> 
                    <img src="img/editpro.png" height="50" width="50" class="center-block"></a>
                    <td><a href="javascript:pasaStock('${midato.codpro}','${midato.nomproducto}');"> 
                    <img src="img/stocklogo.png" height="50" width="50" class="center-block"></a>
                                </tr>`;              
                  
            })  
            template += `</tbody></table>`;  
            $("#tablares").html(template);  
  
        })  
    } //fin de listado 
     
}) 
    