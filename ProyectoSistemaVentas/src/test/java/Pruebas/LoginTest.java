/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pruebas;

import Dao.UsuarioDAO;
import modelo.Usuario;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 🔹 Pruebas unitarias del método login() en UsuarioDAO
 * Proyecto: Sistema de Ventas SGV
 * Autor: Edy Romero
 */

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LoginTest {

    private static UsuarioDAO dao;
    // ⚠️ Definimos los datos de prueba de forma estática para usarlos en todos los tests
    private static final String CORREO_VAL = "juan@test.com";
    private static final String CLAVE_VAL = "1234";
    private static final String ROL_VAL = "cliente";

    @BeforeAll
    static void inicializar() {
        dao = new UsuarioDAO();
        System.out.println("✅ Iniciando pruebas unitarias del módulo de Login...");
        
        // 🗑️ Limpiamos la tabla antes de todas las pruebas para asegurar un estado conocido
        // Asumiendo que UsuarioDAO tiene el método eliminarTodosLosUsuarios()
        dao.eliminarTodosLosUsuarios(); 
    }

    // -------------------------------------------------------------------------
    // 🔹 0. PRE-REQUISITO: REGISTRA EL USUARIO NECESARIO
    // -------------------------------------------------------------------------
    @Test
    @Order(0) // Esta prueba se ejecuta primero
    void registrarUsuarioPrueba() {
        Usuario usuarioPrueba = new Usuario();
        usuarioPrueba.setNombreApellidos("Juan Test");
        usuarioPrueba.setEmail(CORREO_VAL);
        usuarioPrueba.setNombreUsuario("juan_test");
        usuarioPrueba.setContraseña(CLAVE_VAL);
        usuarioPrueba.setRol(ROL_VAL);

        boolean registrado = dao.registrar(usuarioPrueba);
        
        // 📢 Si esta aserción falla, el problema está en tu método DAO.registrar()
        assertTrue(registrado, "❌ FALLO: El usuario de prueba debe registrarse correctamente antes del login.");
        System.out.println("✅ PREREQUISITO: Usuario de prueba registrado con éxito.");
    }
    
    // -------------------------------------------------------------------------
    // 🔹 1. PRUEBA LOGIN CORRECTO
    // -------------------------------------------------------------------------
    @Test
    @Order(1)
    void loginCorrectoDebeRetornarUsuarioValido() {
        // Usamos los datos estáticos que ya fueron registrados en la Prueba 0
        Usuario usuario = dao.login(CORREO_VAL, CLAVE_VAL, ROL_VAL);

        // La aserción que estaba fallando:
        assertNotNull(usuario, "❌ El login con credenciales correctas debe retornar un usuario válido. Revisa DAO.login()");
        
        // Aserciones adicionales para verificar el mapeo de datos
        assertEquals(CORREO_VAL, usuario.getEmail(), "❌ El correo del usuario debe coincidir.");
        assertEquals(ROL_VAL, usuario.getRol(), "❌ El rol del usuario debe coincidir.");

        System.out.println("✅ Prueba 1: Login correcto retornó un usuario válido.");
    }

    // -------------------------------------------------------------------------
    // 🔹 2. PRUEBA LOGIN INCORRECTO
    // -------------------------------------------------------------------------
    @Test
    @Order(2)
    void loginIncorrectoDebeRetornarNull() {
        // ... (Tu prueba original, que debería seguir funcionando)
        String correo = "correo_inexistente@test.com";
        String clave = "clave_invalida";
        String rol = "cliente";

        Usuario usuario = dao.login(correo, clave, rol);

        assertNull(usuario, "❌ El login con credenciales incorrectas debe retornar null.");
        System.out.println("✅ Prueba 2: Login incorrecto retornó null correctamente.");
    }
}