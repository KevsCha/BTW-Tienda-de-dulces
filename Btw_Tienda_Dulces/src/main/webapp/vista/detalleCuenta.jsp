<%@page import="modelo.Usuario"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Datos de la cuenta - Bite the world!</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/detalleCuenta.css">
</head>
<body>
	<header>
		<div class="superior">
			<div>
				<p>Bite The World!</p>
			</div>
			<div class="filtrado">
				<div>
					<!-- Categorías + desplegable -->
					<select name="categoria" aria-label="Categorías">
						<option value="">Categorías</option>
						<option value="snacks">Snacks</option>
						<option value="bebidas">Bebidas</option>
						<option value="dulces">Dulces</option>
					</select>
				</div>

				<p>¿Qué estás buscando?</p>

				<img src="${pageContext.request.contextPath}/img/lupa.png" alt="Lupa"></img>
			</div>

			<div class="miCuenta">
				<img src="${pageContext.request.contextPath}/img/usuario.png" alt="Usuario"></img>
				<p>Mi cuenta</p>
			</div>

			<div>
				<img src="${pageContext.request.contextPath}/img/carrito.png" alt="Carrito"></img>
			</div>
		</div>
		<div class="inferior">
			<p>Todos los productos</p>
			<p>Marcas</p>
			<p>Por país</p>
			<p>Categorías</p>
			<p>Más vendidos</p>
			<p>Novedades</p>
			<p>Comprar por</p>
		</div>
	</header>
	
	<%
		Usuario usuario = (Usuario) request.getAttribute("usuario");
		String nombre = (usuario != null && usuario.getNombre() != null) ? usuario.getNombre() : "Usuario";
		String apellidos = (usuario != null && usuario.getApellidos() != null) ? usuario.getApellidos() : "";
		String email = (usuario != null && usuario.getEmail() != null) ? usuario.getEmail() : "example.btw@bitetheway.com";
		// String telefono = (usuario != null && usuario.getTelefono() != null) ? usuario.getTelefono() : "Introduce tu número"; // Falta actualizar la clase modelo.Usuario con la nueva bbdd
	%>

	<main>
		<section class="card">
			<h1>Datos de la cuenta</h1>
			<p class="subtitulo_pagina">Consulta y actualiza tus datos personales.</p>

			<form action="${pageContext.request.contextPath}/PerfilUsuarioServlet" method="post" class="form_cuenta">
				<div class="datosPerfil campos_grid">
					<div class="campo_grupo">
						<label for="nombre">Nombre</label>
						<input type="text" id="nombre" name="nombre" value="<%=nombre%>">
					</div>

					<div class="campo_grupo">
						<label for="apellidos">Apellidos</label>
						<input type="text" id="apellidos" name="apellidos" value="<%=apellidos%>">
					</div>

					<div class="campo_grupo">
						<label for="email">Correo electrónico</label>
						<input type="email" id="email" name="email" value="<%=email%>">
					</div>

					<div class="campo_grupo">
						<label for="telefono">Teléfono (opcional)</label>
						<input type="tel" id="telefono" name="telefono"	placeholder="Número de telefono">
					</div>
				</div>

				<div class="bloques_extra">
					<div class="card subcard bloque_fila">
						<div class="bloque_texto">
							<h4>Seguridad</h4>
							<p>Actualiza la contraseña de tu cuenta.</p>
						</div>
						<a href="#" class="boton_outline">Cambiar contraseña</a>
					</div>

					<div class="card subcard bloque_fila">
						<div class="bloque_texto">
							<h4>Métodos de pago</h4>
							<p class="metodo_resumen">Tarjeta de ejemplo · ••••4242</p>
							<p>Antes de añadir o eliminar un método, te pediremos verificar tu identidad.</p>
						</div>
						<a href="#" class="boton_outline">Gestionar métodos</a>
					</div>
				</div>

				<div class="acciones_form">
					<a href="${pageContext.request.contextPath}/PerfilUsuarioServlet" class="boton_outline">Volver a mi perfil</a>
					<button type="submit" class="boton_secundario">Guardar cambios</button>
				</div>
			</form>
		</section>
	</main>
</body>
</html>