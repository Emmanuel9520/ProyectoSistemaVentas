/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import modelo.Usuario;
import Util.Conexion; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    // -------------------------------------------------------------------------
    // 🔹 1. MÉTODO LOGIN: Valida email, contraseña Y rol
    // -------------------------------------------------------------------------
    public Usuario login(String email, String contrasena, String rolSeleccionado) {
        Usuario usuario = null;
        // Consulta SQL que requiere que los 3 campos (email, contraseña, rol) coincidan
        String sql = "SELECT * FROM usuario WHERE email = ? AND contraseña = ? AND rol = ?";

        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, contrasena);
            ps.setString(3, rolSeleccionado);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario();
                    // Mapeo de columnas a atributos
                    usuario.setId_usuario(rs.getInt("id_usuario"));
                    usuario.setNombreApellidos(rs.getString("nombre_apellidos"));
                    usuario.setEmail(rs.getString("email"));
                    usuario.setNombreUsuario(rs.getString("nombre_usuario"));
                    usuario.setContraseña(rs.getString("contraseña"));
                    usuario.setRol(rs.getString("rol"));
                    usuario.setUltimoAcceso(rs.getString("ultimo_acceso"));
                }
            } 

        } catch (SQLException e) {
            System.out.println("❌ Error en login(): " + e.getMessage());
        }

        return usuario;
    }

    // -------------------------------------------------------------------------
    // 🔹 2. MÉTODO REGISTRAR: Inserta un nuevo usuario (CON VALIDACIÓN)
    // -------------------------------------------------------------------------
    public boolean registrar(Usuario usuario) {
        
        // 🚀 VALIDACIÓN DE CAMPOS (Maneja nulos y vacíos para que RegistroTest pase)
        if (usuario == null || 
            usuario.getNombreApellidos() == null || usuario.getNombreApellidos().trim().isEmpty() ||
            usuario.getEmail() == null || usuario.getEmail().trim().isEmpty() ||
            usuario.getNombreUsuario() == null || usuario.getNombreUsuario().trim().isEmpty() ||
            usuario.getContraseña() == null || usuario.getContraseña().trim().isEmpty() ||
            usuario.getRol() == null || usuario.getRol().trim().isEmpty()) {
            
            System.out.println("❌ Advertencia: Intento de registro con campos nulos o vacíos detectado.");
            return false; 
        }
        
        boolean registrado = false;
        String sql = "INSERT INTO usuario (nombre_apellidos, email, nombre_usuario, contraseña, rol) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombreApellidos());
            ps.setString(2, usuario.getEmail());
            ps.setString(3, usuario.getNombreUsuario());
            ps.setString(4, usuario.getContraseña());
            ps.setString(5, usuario.getRol());

            registrado = ps.executeUpdate() > 0;

        } catch (SQLException e) {
            // Esto captura la excepción de "Duplicate entry" (clave duplicada)
            System.out.println("❌ Error al registrar usuario: " + e.getMessage());
        }

        return registrado;
    }

    // -------------------------------------------------------------------------
    // 🔹 3. MÉTODO PARA ACTUALIZAR ÚLTIMO ACCESO
    // -------------------------------------------------------------------------
    /**
     * Actualiza la columna 'ultimo_acceso' al timestamp actual.
     * @param email El email del usuario a actualizar.
     * @return true si se actualizó una fila, false en caso contrario.
     */
    public boolean actualizarUltimoAcceso(String email) {
        boolean actualizado = false;
        // Usamos NOW() para obtener la fecha y hora actual de la DB
        String sql = "UPDATE usuario SET ultimo_acceso = NOW() WHERE email = ?";

        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            actualizado = ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar último acceso: " + e.getMessage());
        }
        return actualizado;
    }

    // -------------------------------------------------------------------------
    // 🔹 4. MÉTODO PARA ELIMINAR TODOS LOS USUARIOS (CORREGIDO: Manejo de Foreign Keys)
    // -------------------------------------------------------------------------
    /**
     * 🗑️ Elimina todos los registros de la tabla 'usuario' y reinicia el AUTO_INCREMENT.
     * Deshabilita temporalmente las Foreign Keys para permitir el TRUNCATE.
     * @return true si la operación fue exitosa, false si hubo un error SQL.
     */
    public boolean eliminarTodosLosUsuarios() {
        // El try-with-resources se usará para el PreparedStatement, pero manejamos la Connection manualmente
        Connection con = null;
        try {
            con = Conexion.obtenerConexion();
            
            // 1. Desactivar la verificación de claves foráneas
            try (PreparedStatement psDisable = con.prepareStatement("SET FOREIGN_KEY_CHECKS = 0")) {
                psDisable.executeUpdate();
            }

            // 2. Truncar la tabla (TRUNCATE TABLE no respeta Foreign Keys por defecto)
            String sqlTruncate = "TRUNCATE TABLE usuario";
            try (PreparedStatement psTruncate = con.prepareStatement(sqlTruncate)) {
                psTruncate.executeUpdate();
            }

            // 3. Reactivar la verificación de claves foráneas
            try (PreparedStatement psEnable = con.prepareStatement("SET FOREIGN_KEY_CHECKS = 1")) {
                psEnable.executeUpdate();
            }
            
            System.out.println("✅ Aviso DAO: Tabla 'usuario' vaciada y AUTO_INCREMENT reiniciado.");
            return true;

        } catch (SQLException e) {
            System.out.println("❌ Error DAO al vaciar la tabla 'usuario': " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            // Aseguramos el cierre de la conexión
            if (con != null) {
                 try {
                    con.close();
                 } catch (SQLException e) {
                    System.err.println("Error al cerrar conexión en eliminarTodosLosUsuarios: " + e.getMessage());
                 }
            }
        }
    }
}