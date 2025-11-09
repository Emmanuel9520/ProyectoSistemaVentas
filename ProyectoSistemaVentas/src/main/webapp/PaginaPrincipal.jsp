<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    // Verificar sesión activa
    jakarta.servlet.http.HttpSession sesion = request.getSession(false);
    modelo.Usuario usuario = null;

    if (sesion != null) {
        usuario = (modelo.Usuario) sesion.getAttribute("usuario");
    }

    // Si no hay sesión activa o usuario, redirigir al login
    if (usuario == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Página Principal</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: linear-gradient(120deg, #f0f0f0, #e0e0e0);
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }
        .container {
            background: white;
            padding: 30px;
            border-radius: 15px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            width: 400px;
            text-align: center;
            transition: transform 0.2s ease;
        }
        .container:hover {
            transform: translateY(-3px);
        }
        h1 {
            color: #333;
        }
        p {
            color: #666;
        }
        button {
            background-color: #D32F2F;
            color: white;
            padding: 10px 20px;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            margin-top: 15px;
        }
        button:hover {
            background-color: #B71C1C;
        }
    </style>
</head>
<body>

    <div class="container">
        <h1>Bienvenido, ${usuario.nombre} 👋</h1>
        <p>Has iniciado sesión con el correo: ${usuario.correo}</p>
        <button onclick="logout()">Cerrar Sesión</button>
    </div>

<script>
function logout() {
    fetch('api/logout', { 
        method: 'POST',
        headers: { 'Content-Type': 'application/json' }
    })
    .then(res => res.json())
    .then(data => {
        alert(data.message);
        if (data.success) window.location.href = 'login.jsp';
    })
    .catch(err => console.error('Error:', err));
}
</script>

</body>
</html>