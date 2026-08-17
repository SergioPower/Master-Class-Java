<%@ page import="java.util.*, org.sguzman.apiservlet.webapp.headers.models.*" %>
<%
    List<Producto> productos = (List<Producto>) request.getAttribute("productos");
    Optional<String> username = (Optional<String>) request.getAttribute("username");
    String mensajeRequest = (String) request.getAttribute("mensaje");
    String mensajeApp = (String) request.getServletContext().getAttribute("mensaje");
%>
<%--
  Created by IntelliJ IDEA.
  User: sergi
  Date: 06/08/2026
  Time: 02:11 p.m.
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Listado de productos</title>

</head>
<body>
<h1>Listado de productos</h1>
<% if(username.isPresent()) { %>
    <div>Hola <%=username.get()%>, bienveido!</div>
    <p><a href="<%=request.getContextPath()%>/productos/form">Crear [+]</a></p>
<% } %>
<table>
    <tr>
        <th>id</th>
        <th>nombre</th>
        <th>tipo</th>
        <% if (username.isPresent()) {%>
            <th>precio</th>
            <th>agregar</th>}
            <th>editar</th>
            <th>eliminar</th>
        <%}%>
    </tr>
    <%for (Producto p : productos) {%>
    <tr>
        <td><%=p.getId()%>
        </td>
        <td><%=p.getNombre()%>
        </td>
        <td><%=p.getCategoria().getNombre()%>
        </td>
        <% if (username.isPresent()) {%>
            <td><%=p.getPrecio()%></td>
            <td><a href="<%=request.getContextPath()%>/carro/agregar?id=<%=p.getId()%>">Agregar al carro</a></td>
            <td><a href="<%=request.getContextPath()%>/productos/form?id=<%=p.getId()%>">Editar</a></td>
            <td><a onclick="return confirm('¿Estas seguro que desea eliminar?');"
                    href="<%=request.getContextPath()%>/productos/eliminar?id=<%=p.getId()%>">Eliminar</a></td>
        <%}%>
    </tr>
    <%}%>
</table>

<p><%=mensajeApp%>
</p>
<p><%=mensajeRequest%>
</p>
</body>
</html>
