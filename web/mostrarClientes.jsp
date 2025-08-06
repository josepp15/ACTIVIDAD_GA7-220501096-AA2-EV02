<%-- 
    Document   : mostrarClientes
    Created on : 6/08/2025, 3:27:13 p. m.
    Author     : JOSE
--%>

<%@page import="java.util.List"%>
<%@page import="logica.Cliente"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>MOSTRAR CLIENTES</title>
    </head>
    <body>
        <h1>Lista de clientes registrados</h1>
        
        <%
           List<Cliente>listaClientes = (List) request.getSession().getAttribute("listaClientes");
           int cont = 1;
             for(Cliente usu : listaClientes){       
        %>
        
                  <p><b>Cliente N° <%=cont%> </b></p>
                  <p>Cedula: <%=usu.getCedula()%></p>
                  <p>Nombre: <%=usu.getNombre()%></p>
                  <p>Apellido: <%=usu.getApellido()%></p>
                  <p>Celular: <%=usu.getCelular()%></p>
                  <p>Correo: <%=usu.getCorreo()%></p>
                  <p>_____________________________________________________</p>
                  <% cont = cont + 1; %>
        
        <% }%>
        
        
    </body>
</html>
