/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import logica.Cliente;


@WebServlet(name = "SvFormulario", urlPatterns = {"/SvFormulario"})
public class SvFormulario extends HttpServlet {

    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       
    }

  
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<Cliente>listaCliente = new ArrayList<>();
        listaCliente.add(new Cliente("123456","juan", "vazques", "123456", "juan@gmail.com"));
        listaCliente.add(new Cliente("456789","jose", "lopez", "310254", "jose@gmail.com"));
        listaCliente.add(new Cliente("785421","miguel", "martinez", "3205874", "miguel@gmail.com"));
        listaCliente.add(new Cliente("963258","oscar", "peres", "32269874", "oscar@gmail.com"));
        
        HttpSession misesion = request.getSession();
        misesion.setAttribute("listaClientes", listaCliente);
        
        response.sendRedirect("mostrarClientes.jsp");
        
        
        
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       String cedula = request.getParameter("cedula");
       String nombre = request.getParameter("nombre");
       String apellido = request.getParameter("apellido");
       String celular = request.getParameter("celular");
       String correo = request.getParameter("correo");
       
       System.out.println("cedula es: " + cedula);
       System.out.println("nombre es: " + nombre);
       System.out.println("apellido es: " + apellido);
       System.out.println("celular es: " + celular);
       System.out.println("correo es: " + correo);
       
       response.setContentType("text/html;charset=UTF-8");
PrintWriter out = response.getWriter();
out.println("<h2>Formulario recibido correctamente</h2>");
    }

   
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
