<%@page import="modelo.Usuario"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Bite the world!</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/PerfilUsuario.css">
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

	<main>
		<section class="card">
			<h1>Mi perfil</h1>
			<%
				Usuario usuario = (modelo.Usuario) request.getAttribute("usuario");
				String nombre = (usuario != null && usuario.getNombre() != null) ? usuario.getNombre() : "usuario";
				String email = (usuario != null && usuario.getEmail() != null) ? usuario.getEmail() : "example.btw@bitetheway.com";
			%>
			<div class="saludo">
				<h3>Hola, <%= nombre %></h3>
				<p><%= email %></p>
			</div>

			<div class="datosPerfil">
				<div class="card subcard">
					<h4>Datos de la cuenta</h4>
					<p>Consulta y edita tus datos personales.</p>
					<a href="#" class="card boton_secundario">Ver datos</a>
				</div>
				<div class="card subcard">
					<h4>Historial de pedidos</h4>
					<p>Consulta el estado de tus compras y los detalles de cada
						pedido.</p>
					<a href="#" class="card boton_secundario">Ver pedidos</a>
				</div>
			</div>

			<a href="#" class="card">Cerrar sesión</a>
		</section>
	</main>
</body>
</html>