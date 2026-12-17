<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Login - Bite the World!</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css">
</head>
<body>
	<!-- aquí irá el header -->
	<div class = "login">
		<h1>Login</h1>
	 <form action="${pageContext.request.contextPath}" method="post">
		<div class = "email">
			<label for="email">Email</label>
			<input type="email" id ="email" name = "email" required>
		</div>
		<div class = "password">
			<label for="password">Contraseña</label>
			<input type="password" id ="password" name="password" required>
		</div>
		<% if (request.getAttribute("error") != null) { %>
		    <p class="error"><%= request.getAttribute("error") %></p>
		<% } %>
		<button type="submit">Iniciar Sesión</button>
	</form>
	
		<div class="crear-cuenta">
			<a href="${pageContext.request.contextPath}/vista/registro.jsp">Crear cuenta</a></p>
            <p><a href="#">¿Olvidaste tu contraseña?</a></p>
		</div>
	</div>

</body>
</html>