/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    
    private static final String URL = "jdbc:mysql://localhost:3306/sistema_ventas_s_g_v";
    private static final String USUARIO = "root";
    private static final String CLAVE = "Samara082025$";

    public static Connection obtenerConexion() {
        Connection conexion = null;
        try {
            // Opcional: Carga explícita del driver (redundante en JDBC 4+, pero no daña)
            // Class.forName("com.mysql.cj.jdbc.Driver"); 
            
            conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);
            // 💡 Se eliminó la línea System.out.println("✅ ¡Conexión a la base de datos exitosa!");
            
        } catch (SQLException e) {
            System.out.println("❌ ¡Error de conexión a la base de datos!");
            e.printStackTrace();
        } 
        // Si el driver requiere Class.forName() y no está, se lanzaría una ClassNotFoundException.
        /* catch (ClassNotFoundException e) {
            System.out.println("❌ No se encontró el driver JDBC.");
            e.printStackTrace();
        }*/
        return conexion;
    }

    // El resto de los métodos (cerrarConexion y getConnection) son correctos.
    // ...
}