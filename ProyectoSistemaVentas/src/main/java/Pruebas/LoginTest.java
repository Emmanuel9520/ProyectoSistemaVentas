/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pruebas;

import Dao.UsuarioDAO;
import modelo.Usuario;

import org.junit.jupiter.api.AfterAll;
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
    // Datos fijos para las pruebas (Asume que este usuario existe en tu DB)
    private static final String CORREO_EXISTENTE = "juan@test.com"; 
    private static final String CLAVE_CORRECTA = "1234";
    private static final String ROL_CORRECTO = "cliente";


    @BeforeAll
    static void inicializar() {
        dao = new UsuarioDAO();
        // Opcional: Si quieres asegurar que el usuario de prueba exista, podrías crearlo aquí
        // Nota: Asegúrate de que el usuario de prueba esté creado antes de ejecutar el test.
        System.out.println("✅ Iniciando pruebas unitarias del módulo de Login...");
    }
    
    // Opcional: Si quieres limpiar la DB después de todas las pruebas, puedes usar esto:
    /*
    @AfterAll
    static void limpiarBaseDeDatos() {
        // dao.eliminarTodosLosUsuarios(); 
    }
    */

    // -------------------------------------------------------------------------
    // 🔹 1. PRUEBA LOGIN CORRECTO
    // -------------------------------------------------------------------------
    @Test
    @Order(1)
    void loginCorrectoDebeRetornarUsuarioValido() {
        Usuario usuario = dao.login(CORREO_EXISTENTE, CLAVE_CORRECTA, ROL_CORRECTO);

        assertNotNull(usuario, "❌ El login con credenciales y rol correctos debe retornar un usuario válido.");
        assertEquals(CORREO_EXISTENTE, usuario.getEmail(), "❌ El correo del usuario debe coincidir.");
        assertEquals(ROL_CORRECTO, usuario.getRol(), "❌ El rol del usuario debe coincidir.");

        System.out.println("✅ Prueba 1: Login correcto retornó un usuario válido.");
    }

    // -------------------------------------------------------------------------
    // 🔹 2. PRUEBA LOGIN INCORRECTO (Credenciales inválidas)
    // -------------------------------------------------------------------------
    @Test
    @Order(2)
    void loginIncorrectoDebeRetornarNull() {
        String correoInexistente = "correo_inexistente@test.com";
        String claveInvalida = "clave_invalida";
        
        Usuario usuario = dao.login(correoInexistente, claveInvalida, ROL_CORRECTO);

        assertNull(usuario, "❌ El login con credenciales incorrectas debe retornar null.");
        System.out.println("✅ Prueba 2: Login incorrecto retornó null correctamente.");
    }
    
    // -------------------------------------------------------------------------
    // 🔹 3. PRUEBA ROL INCORRECTO (Credenciales OK, pero Rol seleccionado no coincide)
    // -------------------------------------------------------------------------
    @Test
    @Order(3)
    void loginConRolIncorrectoDebeRetornarNull() {
        String rolIncorrecto = "administrador"; // El usuario juan@test.com no es administrador

        // Email y clave son correctos, pero el rol NO coincide con el de la DB.
        Usuario usuario = dao.login(CORREO_EXISTENTE, CLAVE_CORRECTA, rolIncorrecto);

        // Esperamos null porque la consulta del DAO requiere que el email, clave Y rol coincidan.
        assertNull(usuario, "❌ El login debe fallar (retornar null) si el rol seleccionado no coincide con el rol almacenado.");
        System.out.println("✅ Prueba 3: Login falló correctamente por rol incorrecto.");
    }
}
