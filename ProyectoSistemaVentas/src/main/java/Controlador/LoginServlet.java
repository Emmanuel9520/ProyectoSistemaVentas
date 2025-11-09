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
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Obtener parámetros del formulario
        String email = request.getParameter("email");
        String contrasena = request.getParameter("contrasena");
        String rolSeleccionado = request.getParameter("rol_seleccionado"); 

        // 🚀 1.1. VALIDACIÓN DE ENTRADA (Añadida la verificación trim().isEmpty())
        if (email == null || email.trim().isEmpty() ||
            contrasena == null || contrasena.trim().isEmpty() ||
            rolSeleccionado == null || rolSeleccionado.trim().isEmpty()) {
            
            request.setAttribute("mensajeError", "Todos los campos de credenciales son obligatorios.");
            request.setAttribute("emailAnterior", email);
            request.setAttribute("rolAnterior", rolSeleccionado);
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        // Limpiar espacios en blanco (trim) antes de enviar al DAO
        String emailLimpio = email.trim();
        String contrasenaLimpia = contrasena.trim();
        String rolLimpio = rolSeleccionado.trim();
        
        // 2. Ejecutar la lógica de Login
        Usuario usuario = usuarioDAO.login(emailLimpio, contrasenaLimpia, rolLimpio); 

        if (usuario != null) {
            // ✅ Autenticación y Rol Válidos
            
            // 🚀 2.1. ACTUALIZAR ÚLTIMO ACCESO
            usuarioDAO.actualizarUltimoAcceso(usuario.getEmail());
            
            // 3. Establecer Sesión
            HttpSession session = request.getSession();
            session.setAttribute("logueado", true);
            session.setAttribute("email", usuario.getEmail());
            session.setAttribute("nombre_usuario", usuario.getNombreUsuario()); 
            session.setAttribute("rol", usuario.getRol()); 
            
            // 4. Redirige según el rol
            if ("vendedor".equalsIgnoreCase(usuario.getRol())) {
                response.sendRedirect(request.getContextPath() + "/panelVendedor.jsp"); 
            } else if ("cliente".equalsIgnoreCase(usuario.getRol())) {
                response.sendRedirect(request.getContextPath() + "/panelCliente.jsp"); 
            } else {
                response.sendRedirect(request.getContextPath() + "/home.jsp"); 
            }

        } else {
            // ❌ Error en login
            request.setAttribute("mensajeError", "Credenciales incorrectas o Rol seleccionado no coincide.");
            
            // Mantener los valores para que no se pierdan en el formulario
            request.setAttribute("emailAnterior", email);
            request.setAttribute("rolAnterior", rolSeleccionado);
            
            // Redirige (hace forward) de vuelta al formulario JSP
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}



