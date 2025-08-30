<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login - My Construction</title>
</head>
<body>
    <h2>Iniciar Sesión</h2>
    <form action="login" method="post">
        Usuario: <input type="text" name="username" required><br><br>
        Contraseña: <input type="password" name="password" required><br><br>
        <input type="submit" value="Ingresar">
    </form>
    <p style="color:red;">
        <% if (request.getParameter("error") != null) { %>
            Usuario o contraseña incorrectos.
        <% } %>
    </p>
</body>
</html>
