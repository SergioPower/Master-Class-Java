<%--
  Created by IntelliJ IDEA.
  User: sergi
  Date: 08/07/2026
  Time: 11:48 a.m.
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@page import="java.util.Map" %>
<%
    Map<String, String> errores = (Map<String, String>) request.getAttribute("errores");
%>
<html>
<head>
    <title>Registro Productos</title>
</head>
<body>
<main>
    <h1>Registro de productos</h1>
    <form action="/webapp-form-tarea2/crear" method="post">
        <div>
            <label for="nombre">Nombre:</label>
            <input type="text" name="nombre" id="nombre" value="${param.nombre}" required>
            <%
                if (errores != null && errores.containsKey("nombre")) {
                    out.print("<small style='color:red; '>" + errores.get("nombre") + "</small>");
                }
            %>
        </div>
        <div>
            <label for="precio">Precio:</label>
            <input type="number" id="precio" name="precio" value="${param.precio}" required>
            <%
                if (errores != null && errores.containsKey("precio")) {
                    out.print("<small style='color:red; '>" + errores.get("precio") + "</small>");
                }
            %>
        </div>
        <div>
            <label for="fabricante">Fabricante:</label>
            <input type="text" id="fabricante" name="fabricante" value="${param.fabricante}" min="4" max="10" required>
            <%
                if (errores != null && errores.containsKey("fabricante")) {
                    out.print("<small style='color:red; '>" + errores.get("fabricante") + "</small>");
                }
            %>
        </div>
        <div>
            <label for="categoria">Categoria:</label>
            <select name="categoria" id="categoria">
                <option value="electronica">Electrónica</option>
                <option value="computacion">Computación</option>
                <option value="celulares">Celulares</option>
                <option value="hogar">Hogar</option>
                <option value="cocina">Cocina</option>
                <option value="deportes">Deportes</option>
                <option value="ropa">Ropa</option>
            </select>
        </div>
        <div class="text-center">
            <input type="submit" value="Enviar" class="btn btn-primary btn-lg w-50">
        </div>
    </form>
</main>

</body>
</html>
