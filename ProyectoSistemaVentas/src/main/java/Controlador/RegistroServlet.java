/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controlador;

import Dao.UsuarioDAO;
import modelo.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/RegistroServlet")
public class RegistroServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombreApellidos = request.getParameter("nombre_apellidos");
        String email = request.getParameter("email");
        String nombreUsuario = request.getParameter("nombre_usuario");
        String contraseña = request.getParameter("contraseña");
        String rol = request.getParameter("rol");
        String ultimoAcceso = request.getParameter("ultimo_acceso"); // opcional

        Usuario nuevo = new Usuario();
        nuevo.setNombreApellidos(nombreApellidos);
        nuevo.setEmail(email);
        nuevo.setNombreUsuario(nombreUsuario);
        nuevo.setContraseña(contraseña);
        nuevo.setRol(rol);
        nuevo.setUltimoAcceso(ultimoAcceso);

        UsuarioDAO dao = new UsuarioDAO();
        boolean registrado = dao.registrar(nuevo);

        if (registrado) {
            request.setAttribute("mensajeExito", "Usuario registrado correctamente.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } else {
            request.setAttribute("mensajeError", "Error al registrar usuario.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
        }
    }
}

