/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Api;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import Dao.UsuarioDAO;
import modelo.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/api/login")
public class LoginAPI extends HttpServlet {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 🔹 Configurar la respuesta como JSON
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();
        
        // Objeto temporal para capturar los datos que esperamos del cliente
        class LoginRequest {
            String email;
            String contrasena;
            String rol; 
        }

        try {
            // 🔹 Leer el cuerpo JSON del request y convertirlo
            LoginRequest credenciales = gson.fromJson(request.getReader(), LoginRequest.class);

            // 🔹 1. VALIDACIÓN DE DATOS DE ENTRADA (Validación robusta contra null y cadenas vacías/espacios)
            // Se asume que credenciales.rol es el rol seleccionado por el usuario en el frontend.
            if (credenciales == null ||
                credenciales.email == null || credenciales.email.trim().isEmpty() || 
                credenciales.contrasena == null || credenciales.contrasena.trim().isEmpty() ||
                credenciales.rol == null || credenciales.rol.trim().isEmpty()) { // Validamos también el rol
                
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.print("{\"success\": false, \"message\": \"Datos de login (email, contraseña y rol) incompletos\"}");
                return;
            }
            
            // 💡 Nota: Guardamos los valores limpios de espacios
            String emailLimpio = credenciales.email.trim();
            String contrasenaLimpia = credenciales.contrasena.trim();
            String rolLimpio = credenciales.rol.trim();


            // 🔹 2. VERIFICAR EN LA BASE DE DATOS con el método actualizado del DAO
            // El método login valida email, contraseña Y el rol seleccionado.
            Usuario usuario = usuarioDAO.login(emailLimpio, contrasenaLimpia, rolLimpio);

            if (usuario != null) {
                // ✅ Autenticación Exitosa
                
                // 3. ACTUALIZAR ÚLTIMO ACCESO
                usuarioDAO.actualizarUltimoAcceso(usuario.getEmail());

                // 4. CREAR SESIÓN 
                HttpSession session = request.getSession(true);
                session.setAttribute("logueado", true);
                session.setAttribute("email", usuario.getEmail());
                session.setAttribute("nombre_usuario", usuario.getNombreUsuario()); 
                session.setAttribute("rol", usuario.getRol());
                
                // 5. CONSTRUIR RESPUESTA JSON
                usuario.setContraseña(null); // Evitar enviar la contraseña
                
                String jsonUsuario = gson.toJson(usuario);
                String jsonResponse = "{\"success\": true, \"message\": \"Autenticación exitosa. Bienvenido " 
                                     + usuario.getNombreUsuario() + "\", \"usuario\": " + jsonUsuario + "}";

                response.setStatus(HttpServletResponse.SC_OK);
                out.print(jsonResponse);
            } else {
                // ❌ Fallo de autenticación o rol no coincide
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                out.print("{\"success\": false, \"message\": \"Credenciales (Email/Contraseña/Rol) incorrectas\"}");
            }

        } catch (JsonIOException | JsonSyntaxException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.print("{\"success\": false, \"message\": \"Error en el formato del JSON. Asegúrate de enviar: { \\\"email\\\", \\\"contrasena\\\", \\\"rol\\\" }\"}");
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"success\": false, \"message\": \"Error interno del servidor: " + e.getMessage() + "\"}");
            e.printStackTrace();
        } finally {
            out.flush();
        }
    }
}
