<%@page language="java" import="jakarta.servlet.http.HttpSession" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    // ******************************************************
    // BLOQUE DE SEGURIDAD CRÍTICO
    // ******************************************************
    
    // 1. Intentar recuperar la sesión existente
    HttpSession sesion = request.getSession(false); 
    
    // 2. Variables para la verificación
    boolean estaLogueado = (sesion != null && sesion.getAttribute("logueado") != null && (Boolean)sesion.getAttribute("logueado"));
    String rolUsuario = (sesion != null) ? (String)sesion.getAttribute("rol") : null;
    
    // 3. Comprobar la autenticación y el rol
    // Condición: Si NO está logueado O el rol NO es 'cliente'
    if (!estaLogueado || !"cliente".equalsIgnoreCase(rolUsuario)) {
        
        // Si falla la seguridad, redirige inmediatamente al login
        response.sendRedirect("login.jsp"); 
        return; // Detiene la carga del resto del contenido JSP
    }
    
    // Si la seguridad pasa, obtenemos el nombre de usuario para el saludo
    String nombreUsuario = (String)sesion.getAttribute("nombre_usuario");
%>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>SGV - Panel de Cliente</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f4f9; color: #333; padding: 20px; }
        .container { max-width: 800px; margin: auto; background: #fff; padding: 30px; border-radius: 8px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); }
        h1 { color: #007bff; border-bottom: 2px solid #007bff; padding-bottom: 10px; }
        .welcome { font-size: 1.5em; margin-bottom: 20px; color: #28a745; }
        .logout-link { display: inline-block; margin-top: 30px; padding: 10px 15px; background-color: #dc3545; color: white; text-decoration: none; border-radius: 5px; }
        .logout-link:hover { background-color: #c82333; }
    </style>
</head>
<body>
    <div class="container">
        <h1>Área Personal de Clientes</h1>
        
        <p class="welcome">¡Bienvenido a tu panel, **<%= nombreUsuario != null ? nombreUsuario : "Cliente" %>**!</p>
        
        <p>Como **Cliente**, puedes gestionar tu información y pedidos desde aquí:</p>
        <ul>
            <li>Ver Historial de Pedidos</li>
            <li>Actualizar Datos Personales</li>
            <li>Seguimiento de Envíos</li>
            <li>Escribir Reseñas de Productos</li>
        </ul>
        
        <a href="logout" class="logout-link">Cerrar Sesión</a>
    </div>
</body>
</html>