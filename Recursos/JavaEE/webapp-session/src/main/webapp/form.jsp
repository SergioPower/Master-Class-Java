<%@ page import="org.sguzman.apiservlet.webapp.headers.models.*" %>
<%@ page import="java.util.List" %>

<%--
  Created by IntelliJ IDEA.
  User: sergi
  Date: 08/08/2026
  Time: 08:16 p.m.
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%

    List<Categoria> categorias = (List<Categoria>) request.getAttribute("categorias");

%>


<html>
<head>
    <title>Formulario productos</title>
</head>
<body>

<h1>Formulario productos</h1>

<form action="<%=request.getContextPath()%>/productos/form" method="post">
    <div>
        <label for="nombre">Nombre</label>
        <div>
            <input type="text" name="nombre" id="nombre">
        </div>
    </div>
    <div>
        <label for="precio">Precio</label>
        <div>
            <input type="number" name="precio" id="precio">
        </div>
    </div>
    <div>
        <label for="sky">Sku</label>
        <div>
            <input type="text" name="sky" id="sku">
        </div>
    </div>
    <div>
        <label for="fecha_registro">Fecha Registro</label>
        <div>
            <input type="date" name="fecha_registro" id="fecha_registro">
        </div>
    </div>
    <div>
        <label for="categoria">Categoria</label>
        <div>
            <select name="categoria" id="categoria">
                <option value="">--- Seleccionar ---</option>
                <%for (Categoria c : categorias) {%>
                <option value="<%=c.getId()%>"><%=c.getNombre()%>
                </option>
                <%}%>
            </select>
        </div>
    </div>

    <div>
        <input type="submit" value="Crear">
    </div>

</form>
</body>
</html>
