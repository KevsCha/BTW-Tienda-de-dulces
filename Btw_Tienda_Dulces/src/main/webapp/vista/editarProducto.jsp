<%@ page import="modelo.Producto" %>
<%@ page import="modelo.Categoria" %>
<%@ page import="java.util.List" %>
<%@ page import="modelo.Pais" %>
<%@ page import="modelo.Provedor" %>
<%@ page import="java.util.Objects" %><%--
  Created by IntelliJ IDEA.
  User: Kevin
  Date: 17/12/2026
  Time: 9:46
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Editar Producto</title>
</head>
<body>
<%
    Producto productoAntiguo = (Producto) request.getAttribute("productoAntiguo");
    List<Pais> listaPaises = (List<Pais>) request.getAttribute("listaPaises");
    List<Categoria> listaCategoria = (List<Categoria>) request.getAttribute("listaCategoria");
    List<Provedor> listaProvedores = (List<Provedor>)request.getAttribute("listaProvedores");

    if (productoAntiguo == null){
        System.out.println("ocurrio un error");
        //Redireccionar a una pagina explicando el error
    }
%>
    <div>
        <form method="post" action="productoServlet">
            <!-- Si estás editando, aquí iría el id oculto del producto -->
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="id" value="<%=productoAntiguo.getId()%>">

            <section>
                <h2>Datos del producto</h2>

                <div>
                    <div>
                        <label for="nombre">Nombre *</label>
                        <input type="text" id="nombre" name="nombre" class="form-control" value="<%=productoAntiguo.getNombre()%>" required>
                    </div>

                    <div>
                        <label for="precioUnitario">Precio unitario (€) *</label>
                        <input type="text" id="precioUnitario" name="precioUnitario" class="form-control" value="<%=productoAntiguo.getPrecioUnitario()%>" required>
                    </div>

                    <div>
                        <!-- Traer datos de pais mediante un select de categoria-->
                        <label for="categoriaId">Categoría *</label>
                        <select id="categoriaId" name="categoriaId" class="form-select" required>
                            <option value="<%=productoAntiguo.getCategoria().getId()%>" selected><%=productoAntiguo.getCategoria().getNombre()%></option>
                            <%
                                for (Categoria cat: listaCategoria){
                                    if (!Objects.equals(cat.getId(), productoAntiguo.getCategoria().getId())){
                            %>
                            <option value="<%=cat.getId()%>"><%=cat.getNombre()%></option>
                            <%
                                    }
                                }
                            %>
                        </select>
                    </div>

                    <div>
                        <!-- Traer datos de pais mediante un select de paises-->
                        <label for="paisId">País de origen *</label>
                        <select id="paisId" name="paisId" class="form-select" required>
                            <option value="<%=productoAntiguo.getPais().getId()%>" selected><%=productoAntiguo.getPais().getNombre()%></option>
                            <%
                                for (Pais pais : listaPaises){
                                    if (!Objects.equals(pais.getId(), productoAntiguo.getPais().getId())){

                            %>
                            <option value="<%=pais.getId()%>"><%=pais.getNombre()%></option>
                            <%
                                    }
                                }
                            %>
                        </select>
                    </div>
                    <!-- Traer datos de pais mediante un select de provedores-->
                    <div class="form-group">
                        <label for="proveedorId">Proveedor *</label>
                        <select id="proveedorId" name="provedorId" class="form-select" required>
                            <option value="<%=productoAntiguo.getProvedor().getId()%>" selected><%=productoAntiguo.getProvedor().getNombre()%></option>
                            <%
                                for (Provedor provedor : listaProvedores){
                                    if(!Objects.equals(provedor.getId(),productoAntiguo.getProvedor().getId())){
                            %>
                            <option value="<%=provedor.getId()%>"><%=provedor.getNombre()%></option>
                            <%
                                    }
                                }
                            %>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="stock">Stock *</label>
                        <input type="number" id="stock" name="stock" class="form-control" value="<%=productoAntiguo.getStock()%>" min="0" required>
                    </div>

                    <div class="form-group">
                        <label for="alergenos">Alérgenos</label>
                        <input type="text" id="alergenos" name="alergenos" class="form-control" value="<%=productoAntiguo.getAlergenos()%>" placeholder="Ej. Trigo, leche, soja">
                    </div>

                    <div class="form-group">
                        <label for="imagenUrl">Ruta o URL de imagen</label>
                        <input type="text" id="imagenUrl" name="imagenUrl" class="form-control" value="/uploads/productos/mochi-fresa.jpg" placeholder="/uploads/productos/imagen.jpg">
                    </div>

                    <div class="form-group form-group--full">
                        <label for="activo">Disponibilidad en catálogo *</label>
                        <select id="activo" name="activo" class="form-select" required>
                            <option value="<%=productoAntiguo.getActivo()%>" selected><%if (productoAntiguo.getActivo().equals("1"))%> Activo (1)</option>
                            <option value="0">Inactivo (0)</option>
                        </select>
                    </div>

                    <div class="form-group form-group--full">
                        <label for="descripcion">Descripción</label>
                        <textarea id="descripcion" name="descripcion" class="form-textarea"><%=productoAntiguo.getDescripcion()%></textarea>
                    </div>
                </div>

                <p class="required-note">* Campos obligatorios</p>
            </section>
            <div class="form-actions">
                <a href="productoServlet?action=mostrar" class="btn btn--secondary">Cancelar</a>
                <button type="submit" class="btn btn--primary">Guardar cambios</button>
            </div>
        </form>

    </div>
</body>
</html>
