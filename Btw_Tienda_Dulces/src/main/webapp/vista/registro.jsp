<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Registro - Bite the World!</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/registro.css">
</head>
<body>
	<!-- aquí irá el header -->
	<div class = "crear-cuenta">
			<h1>Crear cuenta</h1>
		<form action="${pageContext.request.contextPath}/registro" method="post">
			<div class = "nombre">
				<label for="nombre">Nombre</label>
				<input type="text" id ="nombre" name = "nombre" required>
			</div>
			<div class = "apellido">
				<label for="apellido">Apellido</label>
				<input type="text" id ="apellido" name = "apellido" required>
			</div>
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
			<button type="submit">Crear cuenta</button>
		</form>
		
			<div class="iniciar-sesion">
				<p>Ya tienes cuenta? <a href="${pageContext.request.contextPath}/login">Iniciar sesión</a></p>
			</div>

		</div>
</body>
</html>