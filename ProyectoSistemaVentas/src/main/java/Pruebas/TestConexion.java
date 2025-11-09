/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pruebas;

import Util.Conexion;
import java.sql.Connection;
import java.sql.SQLException;

public class TestConexion {
    public static void main(String[] args) {
        // Usamos try-with-resources para asegurar que la conexión se cierre automáticamente
        // 🚨 CAMBIO AQUÍ: Usamos obtenerConexion() en lugar de getConnection()
        try (Connection con = Conexion.obtenerConexion()) { 
            
            if (con != null) {
                // Si llegamos aquí, la conexión no es null, es decir, fue exitosa.
                System.out.println("✅ Conexión a la BD establecida y abierta correctamente.");
                
                // Opcional: Verificar si la conexión está realmente abierta
                if (!con.isClosed()) {
                    System.out.println("Status: Conexión activa.");
                }
                
            } else {
                // Si con es null, la clase Conexion.obtenerConexion ya imprimió el error SQL.
                System.out.println("❌ Falla crítica: La conexión retornó null.");
            }
        } catch (SQLException e) {
            // Este catch atraparía errores al intentar cerrar la conexión (si con.close() falla)
            System.err.println("❌ Error al cerrar la conexión: " + e.getMessage());
        } catch (Exception e) {
            // Este catch es genérico, aunque el try-with-resources maneja la mayoría de los cierres
            System.err.println("❌ Error inesperado durante la prueba: " + e.getMessage());
            e.printStackTrace();
        }
    }
}