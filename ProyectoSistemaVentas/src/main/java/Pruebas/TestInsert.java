/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pruebas;

import Dao.UsuarioDAO;
import modelo.Usuario;
import Util.Conexion;
import java.sql.Connection;

public class TestInsert {

    public static void main(String[] args) {

        // 🔹 Usamos try-with-resources: La conexión se cierra automáticamente al salir del bloque.
        try (Connection conexion = Conexion.obtenerConexion()) {
            
            // 1. Verificación de la Conexión
            if (conexion == null) {
                // Si la conexión es null, el error ya se imprimió en la clase Conexion.
                System.out.println("❌ Proceso detenido: No se pudo establecer conexión con la base de datos.");
                return;
            } else {
                System.out.println("✅ Conexión establecida correctamente con la base de datos.");
            }

            // 2. Crear el objeto DAO y el nuevo usuario
            UsuarioDAO dao = new UsuarioDAO();
            Usuario nuevo = new Usuario();

            // Cargamos los datos que queremos insertar (Asegúrate de que este email sea único)
            nuevo.setNombreApellidos("Juan Perez");
            nuevo.setEmail("juan@test.com"); 
            nuevo.setNombreUsuario("Jperez");
            nuevo.setContraseña("1234");
            nuevo.setRol("cliente");
            // Nota: El último acceso usualmente lo maneja la DB o el DAO en la inserción, 
            // por eso la línea de abajo se puede omitir o manejar con el valor por defecto de la DB.
            // nuevo.setUltimoAcceso("2025-10-16 14:55:00"); 

            // 3. Insertamos en la base de datos
            boolean ok = dao.registrar(nuevo);

            if (ok) {
                System.out.println("✅ Usuario insertado correctamente en la base de datos.");
            } else {
                System.out.println("❌ No se pudo insertar el usuario. (Podría ser un duplicado o campos vacíos).");
            }

        } catch (Exception e) {
            // Este catch captura cualquier error que pueda ocurrir durante el proceso o el cierre.
            System.err.println("❌ Error inesperado durante la prueba de inserción: " + e.getMessage());
            e.printStackTrace();
        }
    }
}