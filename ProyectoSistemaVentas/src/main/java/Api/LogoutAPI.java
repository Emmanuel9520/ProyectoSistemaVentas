/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package api;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/api/logout")
public class LogoutAPI extends HttpServlet {

    /**
     * Maneja las solicitudes GET y POST para cerrar la sesión del usuario.
     */
    protected void handleLogout(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Obtener la sesión existente (no crear una nueva si no hay)
        HttpSession session = request.getSession(false);

        if (session != null) {
            // Log opcional (para consola del servidor)
            String userEmail = (String) session.getAttribute("email");
            if (userEmail != null) {
                System.out.println("Cerrando sesión para usuario: " + userEmail);
            }

            // 2. INVALIDAR LA SESIÓN (Acción principal de logout)
            session.invalidate();
        }

        // 3. REDIRECCIÓN CRUCIAL:
        // Redirigimos al inicio de sesión.
        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Correcto: Acepta la solicitud GET enviada por la redirección del JSP.
        handleLogout(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Correcto: Acepta el método POST (más seguro) si lo usas.
        handleLogout(request, response);
    }
}
