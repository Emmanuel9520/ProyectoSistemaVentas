<%@page language="java" import="java.sql.*, jakarta.servlet.http.HttpSession" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    // ************************************************
    //  BLOQUE DE LÓGICA DE AUTENTICACIÓN
    // ************************************************
    String mensajeError = null;
    
    // Solo ejecuta la lógica si el formulario ha sido enviado
    if ("Ingresar".equals(request.getParameter("btn_ingresar"))) {
        
        // 1. Obtener parámetros: Email, Contraseña y Rol seleccionado
        String emailIngresado = request.getParameter("email");
        String contrasena = request.getParameter("contrasena");
        String rolSeleccionado = request.getParameter("rol_seleccionado");

       // 2. Configuración de Conexión
       final String URL = "jdbc:mysql://localhost:3306/sistema_ventas_s_g_v";
       final String USER = "root";
       final String PASS = "Samara082025$"; // ¡Corregido el cierre de comillas!
       final String DRIVER = "com.mysql.cj.jdbc.Driver";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            // Cargar el driver
            Class.forName(DRIVER);
            con = DriverManager.getConnection(URL, USER, PASS);
            
            // 3. Consulta SQL: Valida Email, Contraseña Y Rol
            String sql = "SELECT rol, nombre_usuario FROM usuario WHERE email = ? AND contraseña = ? AND rol = ?";
            
            ps = con.prepareStatement(sql);
            ps.setString(1, emailIngresado);
            ps.setString(2, contrasena); // ¡RECUERDA USAR HASHING EN PRODUCCIÓN!
            ps.setString(3, rolSeleccionado);
            
            rs = ps.executeQuery();

            if (rs.next()) {
                // Autenticación Exitosa
                String rolUsuarioDB = rs.getString("rol");
                String nombreUsuarioDB = rs.getString("nombre_usuario"); 
                
                // 4. Crear Sesión y Guardar Datos
                HttpSession sesion = request.getSession();
                sesion.setAttribute("logueado", true);
                sesion.setAttribute("email", emailIngresado);
                sesion.setAttribute("nombre_usuario", nombreUsuarioDB); 
                sesion.setAttribute("rol", rolUsuarioDB); 
                
                // 5. Actualizar Último Acceso
                String sqlUpdate = "UPDATE usuario SET ultimo_acceso = NOW() WHERE email = ?";
                PreparedStatement psUpdate = con.prepareStatement(sqlUpdate);
                psUpdate.setString(1, emailIngresado);
                psUpdate.executeUpdate();
                psUpdate.close();

                // 6. Redirigir según el rol
                if ("vendedor".equalsIgnoreCase(rolUsuarioDB)) {
                    response.sendRedirect("panelVendedor.jsp");
                } else if ("cliente".equalsIgnoreCase(rolUsuarioDB)) {
                    response.sendRedirect("panelCliente.jsp");
                } else {
                    response.sendRedirect("home.jsp"); 
                }
                return; // Detiene la ejecución del JSP
            } else {
                // Autenticación Fallida
                mensajeError = "Credenciales incorrectas o Rol seleccionado no coincide.";
            }

        } catch (ClassNotFoundException e) {
            // Este error ocurre si falta el JAR del conector MySQL
            mensajeError = "Error interno del servidor: Falta el driver JDBC.";
            e.printStackTrace();
        } catch (SQLException e) {
            // Este error ocurre si la URL, USER, o PASS son incorrectos, o si MySQL no está corriendo
            mensajeError = "Error de conexión a la base de datos. Verifica la configuración.";
            e.printStackTrace();
        } finally {
            // 7. Cerrar recursos
            try {
                if (rs != null) rs.close();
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
    <title>SGV - Iniciar Sesión</title>
    <style>
        /* Estilos CSS Espaciosos y Profesionales */
        body {
            font-family: Arial, sans-serif;
            background-color: #f0f2f5;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            margin: 0;
        }

        .login-container {
            background-color: #ffffff;
            padding: 40px; 
            border-radius: 10px;
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
            width: 100%;
            max-width: 400px; 
            text-align: center;
        }

        .login-container h2 {
            color: #17a2b8;
            margin-bottom: 30px; 
            font-size: 28px; 
            font-weight: 700;
        }

        .login-container label {
            display: block;
            text-align: left;
            margin-bottom: 8px; 
            color: #555;
            font-weight: bold;
            font-size: 16px; 
        }

        .login-container input[type="email"],
        .login-container input[type="password"],
        .login-container select {
            width: calc(100% - 20px);
            padding: 12px; 
            margin-bottom: 20px; 
            border: 1px solid #ced4da;
            border-radius: 5px;
            font-size: 16px; 
            box-sizing: border-box;
            transition: border-color 0.3s ease;
        }

        .login-container input:focus,
        .login-container select:focus {
            border-color: #007bff;
            outline: none;
        }

        .login-container input[type="submit"] {
            width: 100%;
            padding: 12px;
            background-color: #007bff;
            color: white;
            border: none;
            border-radius: 5px;
            font-size: 18px; 
            cursor: pointer;
            transition: background-color 0.3s ease;
        }

        .login-container input[type="submit"]:hover {
            background-color: #0056b3;
        }

        .error-message {
            color: #dc3545;
            margin-top: 20px; 
            font-size: 15px; 
            font-weight: bold;
        }

        .register-link {
            margin-top: 25px; 
            font-size: 15px; 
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
    </style>
</head>
<body>

    <div class="login-container">
        <h2>Sistema SGV</h2>
        
        <form method="POST" action="login.jsp">
            
            <label for="email">📧 Email:</label>
            <input type="email" id="email" name="email" required autofocus><br>

            <label for="contrasena">🔒 Contraseña:</label>
            <input type="password" id="contrasena" name="contrasena" required><br>
            
            <label for="rol_seleccionado">👤 Ingresar como:</label>
            <select id="rol_seleccionado" name="rol_seleccionado" required>
                <option value="">-- Seleccione Rol --</option>
                <option value="vendedor">Vendedor</option>
                <option value="cliente">Cliente</option>
            </select><br>

            <input type="submit" value="Ingresar" name="btn_ingresar">
        </form>

        <%-- Mostrar mensaje de error si existe --%>
        <% 
            if (mensajeError != null && !mensajeError.isEmpty()) {
                out.println("<p class='error-message'>" + mensajeError + "</p>");
            }
        %>

        <div class="register-link">
            ¿Aún no te **has registrado**? <a href="registro.jsp">Crea una cuenta aquí</a>
        </div>
    </div>
</body>
</html>