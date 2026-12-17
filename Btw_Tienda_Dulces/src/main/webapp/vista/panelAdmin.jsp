<%--
  Created by IntelliJ IDEA.
  User: Kevin
  Date: 09/12/2026
  Time: 11:42
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>Panel administrado</title>
  </head>
  <body>
  <!-- Verificar si el rol del usuario, ver en memoria -->

  <!-- form para subir datos ALTA -->
  <%
  %>
    <form id="formAlta" action="${pageContext.request.contextPath}/panelAdmin" method="post">
      <%-- Indica al servlet qué acción ejecutar si compartes /panelAdmin para varias operaciones --%>
      <input type="hidden" name="altaProducto" value="alta" />

      <div>
        <label for="nombreProducto">Nombre</label>
        <input type="text" id="nombreProducto" name="nombre" required maxlength="150" />
      </div>
      <div>
        <label for="stockProducto">Stock</label>
        <input type="number" id="stockProducto" name="stock" min="0" step="1" required />
      </div>
      <div>
        <label for="precioUnitario">Precio unitario (€)</label>
        <input type="number" id="precioUnitario" name="precioUnitario" min="0" step="0.01" required />
      </div>
      <div>
        <label for="alergenos">Alérgenos</label>
        <input type="text" id="alergenos" name="alergenos" maxlength="255" placeholder="Ej. Gluten, lactosa o Sin alérgenos" />
      </div>
      <div>
        <label for="descripcion">Descripción</label>
        <textarea id="descripcion" name="descripcion" rows="3" cols="40" maxlength="500"></textarea>
      </div>
      <div>
        <label for="imagenUrl">URL de imagen</label>
        <input type="text" id="imagenUrl" name="imagenUrl" maxlength="255" placeholder="Ej. /img/dulces/nubes.jpg o https://..." />
      </div>
      <div>
        <label for="idPais">ID País</label>
        <input type="number" id="idPais" name="idPais" min="1" step="1" required />
      </div>
      <div>
        <label for="idCategoria">ID Categoría</label>
        <input type="number" id="idCategoria" name="idCategoria" min="1" step="1" required />
      </div>
      <div>
        <label for="idProvedor">ID Proveedor</label>
        <input type="number" id="idProvedor" name="idProvedor" min="1" step="1" required />
      </div>
      <div>
        <label for="activo">Activo</label>
        <input type="checkbox" id="activo" name="activo" value="1" checked />
      </div>
      <div>
        <button type="submit">Guardar producto</button>
        <button type="reset">Limpiar</button>
      </div>
    </form>
  <!-- form para eliminar datos MOSTRAR -->
    <form id="formMostrarUsuarios" action="${pageContext.request.contextPath}/productoServlet" method="post">
      <input type="hidden" name="action" value="mostrar" />

      <div>
        <button type="submit">Mostrar todos los usuarios</button>
      </div>
    </form>
  <!-- form para subir datos UPDATE -->
  <form action="formActualizarDatos">

  </form>
  <!-- form para subir datos DELETE -->
  <br>
  <a href="./mostraProductos.jsp">Productos</a>
  </body>
</html>
