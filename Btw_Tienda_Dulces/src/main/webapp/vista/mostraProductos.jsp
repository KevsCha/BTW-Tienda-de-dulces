<%--
  Created by IntelliJ IDEA.
  User: Kevin
  Date: 17/12/2026
  Time: 5:36
  To change this template use File | Settings | File Templates.
--%>
<%@ page import="modelo.Producto" %>
<%@ page import="java.util.List" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"	pageEncoding="UTF-8"%>
<html>
<head>
    <title>Mostrar Productos</title>
</head>
<body>
<%
    List<Producto> productos = (List<Producto>) request.getAttribute("listaProductos");
%>
<div class="">
    <table class="">
        <thead>
        <tr>
            <th>Producto</th>
            <th>Categoría</th>
            <th>País</th>
            <th>Precio</th>
            <th>Stock</th>
            <th>Estado</th>
            <th>Acciones</th>
        </tr>
        </thead>
        <tbody>
        <%
            for (Producto p: productos) {
        %>
        <tr>
            <td><%=p.getNombre()%></td>
            <td><%=p.getCategoria().getNombre()%></td>
            <td><%=p.getPais().getNombre()%></td>
            <td><%=p.getPrecioUnitario()%></td>
            <td><%=p.getStock()%></td>
            <td><span><%=p.getActivo()%></span></td>
            <td>
                <div>
                    <a href="${pageContext.request.contextPath}/productoServlet?action=prepare_data&id=<%=p.getId()%>" class="action-link action-link--edit">Editar</a>
                    <form method="post" action="${pageContext.request.contextPath}/productoServlet"
                          onsubmit="return confirm('¿Eliminar este producto?');">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="<%=p.getId()%>">
                        <button type="submit" class="action-link action-link--delete">Eliminar</button>
                    </form>
                </div>
            </td>
        </tr>
        <%
            }
        %>
        <tr>
            <td><%%></td>
        </tr>

        </tbody>
    </table>
</div>
</body>
</html>
