package com.mycompany.proyectosistemaventas;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/**
 * Configuración base para los servicios REST del proyecto Sistema de Ventas SGV
 * Autor: Edy Romero
 * Descripción: Define el punto base de acceso para las APIs RESTful.
 */
@ApplicationPath("resources") // URL base → http://localhost:8080/ProyectoSistemaVentas/resources/
public class JakartaEE10Resource extends Application {
    // No requiere métodos adicionales; la configuración base de JAX-RS es suficiente.
}
