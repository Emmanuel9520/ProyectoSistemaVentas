/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pruebas;

import Dao.UsuarioDAO;
import modelo.Usuario;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 🔹 Pruebas unitarias del método registrar() en UsuarioDAO
 */

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class RegistroTest {

    private static UsuarioDAO dao;
    // Usamos un email único para que las pruebas 1 y 2 sean coherentes
    private static final String EMAIL_BASE = "test_user_registro@email.com"; 

    @BeforeAll
    static void inicializar() {
        dao = new UsuarioDAO();
        // Limpiamos la tabla antes de iniciar todas las pruebas para asegurar un estado inicial conocido
        dao.eliminarTodosLosUsuarios(); 
        System.out.println("✅ Iniciando pruebas unitarias del módulo de Registro...");
    }
    
    @AfterAll
    static void limpiarBaseDeDatos() {
        // Opcional: limpiar la tabla al finalizar todas las pruebas
        dao.eliminarTodosLosUsuarios();
    }

    // -------------------------------------------------------------------------
    // 🔹 1. PRUEBA REGISTRO EXITOSO
    // -------------------------------------------------------------------------
    @Test
    @Order(1)
    void registroExitosoDebeRetornarTrue() {
        Usuario usuario = new Usuario();
        usuario.setNombreApellidos("Test User");
        usuario.setEmail(EMAIL_BASE); 
        usuario.setNombreUsuario("testUser");
        usuario.setContraseña("pass123");
        usuario.setRol("cliente");

        boolean registrado = dao.registrar(usuario);

        assertTrue(registrado, "❌ El registro debería haberse completado correctamente.");
        System.out.println("✅ Prueba 1: Registro exitoso completado.");
    }

    // -------------------------------------------------------------------------
    // 🔹 2. PRUEBA REGISTRO DUPLICADO
    // -------------------------------------------------------------------------
    @Test
    @Order(2)
    void registroDuplicadoDebeRetornarFalse() {
        // Intenta registrar el mismo email de la Prueba 1
        Usuario usuarioDuplicado = new Usuario();
        usuarioDuplicado.setNombreApellidos("Otro Nombre");
        usuarioDuplicado.setEmail(EMAIL_BASE); // Email duplicado
        usuarioDuplicado.setNombreUsuario("otroDuplicado");
        usuarioDuplicado.setContraseña("pass456");
        usuarioDuplicado.setRol("cliente");
        
        // El DAO retornará false porque la base de datos lanza un error de clave única.
        boolean registradoDuplicado = dao.registrar(usuarioDuplicado); 

        assertFalse(registradoDuplicado, "❌ No debería permitir registrar un correo ya existente.");
        System.out.println("✅ Prueba 2: Registro duplicado rechazado correctamente.");
    }

    // -------------------------------------------------------------------------
    // 🔹 3. PRUEBA REGISTRO CON CAMPOS VACÍOS (La que fallaba)
    // -------------------------------------------------------------------------
    @Test
    @Order(3)
    void registroConCamposVaciosDebeRetornarFalse() {
        Usuario usuario = new Usuario();
        usuario.setNombreApellidos(""); // Vacío
        usuario.setEmail("");           // Vacío
        usuario.setNombreUsuario("vacio"); // Solo falta uno
        usuario.setContraseña("");      // Vacío
        usuario.setRol("");             // Vacío

        // Gracias a la validación en UsuarioDAO, esto ahora retornará 'false'
        boolean registrado = dao.registrar(usuario);

        assertFalse(registrado, "❌ No debería permitir registrar un usuario con campos vacíos.");
        System.out.println("✅ Prueba 3: Registro con campos vacíos falló correctamente.");
    }
}