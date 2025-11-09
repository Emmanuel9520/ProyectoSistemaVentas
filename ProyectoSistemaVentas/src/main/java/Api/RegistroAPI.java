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

@WebServlet("/api/registro")
public class RegistroAPI extends HttpServlet {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 🔹 Configurar respuesta JSON
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();

        try {
            // 🔹 Leer el cuerpo del JSON y convertirlo a un objeto Usuario
            Usuario nuevoUsuario = gson.fromJson(request.getReader(), Usuario.class);

            // 🔹 Validar que los campos esenciales no estén vacíos
            if (nuevoUsuario == null ||
                nuevoUsuario.getNombreApellidos() == null || nuevoUsuario.getNombreApellidos().isEmpty() ||
                nuevoUsuario.getEmail() == null || nuevoUsuario.getEmail().isEmpty() ||
                nuevoUsuario.getNombreUsuario() == null || nuevoUsuario.getNombreUsuario().isEmpty() ||
                nuevoUsuario.getContraseña() == null || nuevoUsuario.getContraseña().isEmpty()) {

                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.print("{\"success\": false, \"message\": \"Datos incompletos o inválidos para el registro\"}");
                return;
            }

            // 🔹 Asignar valores por defecto si no vienen desde el frontend
            if (nuevoUsuario.getRol() == null || nuevoUsuario.getRol().isEmpty()) {
                nuevoUsuario.setRol("usuario"); // valor por defecto
            }

            // 🔹 Registrar el usuario usando el DAO
            boolean registrado = usuarioDAO.registrar(nuevoUsuario);

            if (registrado) {
                response.setStatus(HttpServletResponse.SC_CREATED);
                String jsonUsuario = gson.toJson(nuevoUsuario);
                out.print("{\"success\": true, \"message\": \"Usuario registrado exitosamente\", \"usuario\": " + jsonUsuario + "}");
            } else {
                response.setStatus(HttpServletResponse.SC_CONFLICT);
                out.print("{\"success\": false, \"message\": \"No se pudo registrar el usuario (posible duplicado de email o nombre de usuario)\"}");
            }

        } catch (JsonIOException | JsonSyntaxException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.print("{\"success\": false, \"message\": \"Error en el formato del JSON: " + e.getMessage() + "\"}");
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"success\": false, \"message\": \"Error interno del servidor: " + e.getMessage() + "\"}");
        } finally {
            out.flush();
        }
    }
}