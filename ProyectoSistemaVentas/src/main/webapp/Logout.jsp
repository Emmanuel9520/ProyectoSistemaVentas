<%--
    logout.jsp
    Propósito: Iniciar el proceso de cierre de sesión y redirigir al Servlet de Logout API.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cerrando Sesión...</title>
</head>
<body>
<%
    // Construye la URL del Servlet de Logout API.
    String logoutUrl = request.getContextPath() + "/api/logout";
    
    // Redirige la solicitud al Servlet encargado de la lógica de logout.
    // Esta es una solicitud GET (válida para LogoutAPI).
    response.sendRedirect(logoutUrl);
%>

    <p>Por favor, espere mientras cerramos su sesión. Redirigiendo a /api/logout...</p>

</body>
</html>
