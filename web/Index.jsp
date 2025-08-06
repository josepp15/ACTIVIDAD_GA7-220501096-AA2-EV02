<%-- 
    Document   : Index
    Created on : 6/08/2025, 12:59:52 p. m.
    Author     : JOSE
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>FORMULARIO</title>
    </head>
    <body>
        <h1>DATOS DEL CLIENTE</h1>
    <form  acttion="SvFormulario" method="POST">
        
        <p><label>Cedula: </label><input type="text" name="cedula"></p>
        <p><label>Nombre: </label><input type="text" name="nombre"></p>
        <p><label>Apellido: </label><input type="text" name="apellido"></p>
        <p><label>Celular: </label><input type="text" name="celular"></p>
        <p><label>Correo: </label><input type="text" name="correo"></p>
        <button type="submit" >Enviar</button>
   
  </form>
        
        <h1>Ver lista de clientes</h1>
        <p>Para ver los datos cargados de los clientes haga click en el siguiente boton</p>
        <form action="SvFomulario" method="GET">
            <button type="submit" >MOSTRAR CLIENTES</button>     
        </form>    
        
        
        
    </body>
</html>
