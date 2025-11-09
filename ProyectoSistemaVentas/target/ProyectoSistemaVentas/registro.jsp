<%@page language="java" import="java.sql.*, jakarta.servlet.http.HttpSession" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    // ************************************************
    //  BLOQUE DE LÓGICA DE REGISTRO (SIN CAMBIOS)
    // ************************************************
    String mensajeRegistro = null; // Para mostrar éxito o error
    
    if ("Registrarme".equals(request.getParameter("btn_registrar"))) {
        
        // 1. Obtener parámetros
        String nombreApellidos = request.getParameter("nombre_apellidos");
        String email = request.getParameter("email");
        String nombreUsuario = request.getParameter("nombre_usuario");
        String contrasena = request.getParameter("contrasena");
        String rol = request.getParameter("rol");
        
        // 2. Configuración de Conexión (¡AJUSTA ESTO A TU ENTORNO!)
        final String URL = "jdbc:mysql://localhost:3306/sistema_ventas_s_g_v";
        final String USER = "root";
        final String PASS = "Samara082025$"; // ¡Corregido el cierre de comillas!
        final String DRIVER = "com.mysql.cj.jdbc.Driver";

        Connection con = null;
        PreparedStatement ps = null;

        try {
            // Cargar el driver
            Class.forName(DRIVER);
            con = DriverManager.getConnection(URL, USER, PASS);
            
            // 3. Consulta SQL para la inserción
            String sql = "INSERT INTO usuario (nombre_apellidos, email, nombre_usuario, contraseña, rol, ultimo_acceso) VALUES (?, ?, ?, ?, ?, NULL)";
            
            ps = con.prepareStatement(sql);
            ps.setString(1, nombreApellidos);
            ps.setString(2, email);
            ps.setString(3, nombreUsuario);
            ps.setString(4, contrasena); // ¡RECORDATORIO: Usa HASHING!
            ps.setString(5, rol);
            
            int filasAfectadas = ps.executeUpdate();

            if (filasAfectadas > 0) {
                mensajeRegistro = "<span style='color: green;'>✅ ¡Registro exitoso! Ya puedes <a href='login.jsp'>iniciar sesión</a>.</span>";
            } else {
                mensajeRegistro = "❌ No se pudo completar el registro. Inténtalo de nuevo.";
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            mensajeRegistro = "❌ Error: El Email o Nombre de Usuario ya está registrado.";
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            mensajeRegistro = "❌ Error interno: Driver JDBC no encontrado.";
            e.printStackTrace();
        } catch (SQLException e) {
            mensajeRegistro = "❌ Error de conexión a la base de datos: " + e.getMessage();
            e.printStackTrace();
        } finally {
            // 4. Cerrar recursos
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>SGV - Registro de Usuario</title>
    <style>
        /* Estilos CSS (Versión Compacta, sin cambios) */
        body {
            font-family: Arial, sans-serif;
            background-color: #f0f2f5;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            margin: 0;
        }

        .register-container {
            background-color: #ffffff;
            padding: 30px; 
            border-radius: 10px;
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
            width: 100%;
            max-width: 350px; 
            text-align: center;
        }

        .register-container h2 {
            color: #17a2b8;
            margin-bottom: 25px; 
            font-size: 24px; 
            font-weight: 700;
        }
        
        .register-container label {
            display: block;
            text-align: left;
            margin-bottom: 5px; 
            color: #555;
            font-weight: bold;
            font-size: 14px; 
        }

        .register-container input[type="text"],
        .register-container input[type="email"],
        .register-container input[type="password"],
        .register-container select {
            width: calc(100% - 20px);
            padding: 10px; 
            margin-bottom: 15px; 
            border: 1px solid #ced4da;
            border-radius: 5px;
            font-size: 15px; 
            box-sizing: border-box;
            transition: border-color 0.3s ease;
        }

        .register-container input:focus,
        .register-container select:focus {
            border-color: #007bff;
            outline: none;
        }

        .register-container input[type="submit"] {
            width: 100%;
            padding: 10px; 
            background-color: #28a745;
            color: white;
            border: none;
            border-radius: 5px;
            font-size: 16px; 
            cursor: pointer;
            transition: background-color 0.3s ease;
        }

        .register-container input[type="submit"]:hover {
            background-color: #1e7e34;
        }

        .register-link {
            margin-top: 20px; 
            font-size: 14px; 
            color: #666;
        }

        .register-link a {
            color: #17a2b8;
            text-decoration: none;
            font-weight: bold;
        }

        .register-link a:hover {
            text-decoration: underline;
        }

        .message-box {
            margin-top: 15px; 
            padding: 10px;
            border-radius: 5px;
            font-weight: bold;
            text-align: center;
        }
    </style>
</head>
<body>

    <div class="register-container">
        <h2>Registra los Datos Solicitados</h2>
        
        <% 
            if (mensajeRegistro != null) {
                out.println("<div class='message-box'>" + mensajeRegistro + "</div>");
            }
        %>

        <form method="POST" action="registro.jsp">
            
            <label for="nombre_apellidos">📝 Nombre y Apellidos:</label>
            <input type="text" id="nombre_apellidos" name="nombre_apellidos" required autofocus><br>
            
            <label for="email">📧 Email:</label>
            <input type="email" id="email" name="email" required><br>
            
            <label for="nombre_usuario">👤 Nombre de Usuario:</label>
            <input type="text" id="nombre_usuario" name="nombre_usuario" required><br>

            <label for="contrasena">🔒 Contraseña:</label>
            <input type="password" id="contrasena" name="contrasena" required><br>
            
            <label for="rol">🛠️ Tipo de Cuenta:</label>
            <select id="rol" name="rol" required>
                <option value="">-- Seleccione Rol --</option>
                <option value="vendedor">Vendedor</option>
                <option value="cliente">Cliente</option>
            </select><br>

            <input type="submit" value="Registrarme" name="btn_registrar">
        </form>

        <div class="register-link">
            ¿Ya tienes una cuenta? <a href="login.jsp">Iniciar Sesión</a>
        </div>
    </div>
</body>
</html>
