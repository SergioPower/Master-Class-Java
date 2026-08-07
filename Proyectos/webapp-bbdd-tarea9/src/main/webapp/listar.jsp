<%@ page import="model.Curso" %>
<%@ page import="java.util.List" %><%--
  Created by IntelliJ IDEA.
  User: sergi
  Date: 06/08/2026
  Time: 07:13 p.m.
  To change this template use File | Settings | File Templates.
--%>
<%
    List<Curso> cursos = (List<Curso>) request.getAttribute("cursos");
%>


<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Tarea 9: Listado de cursos</title>
</head>
<body>
<h1>Tarea 9: Listado de cursos</h1>
<form action="<%=request.getContextPath()%>/cursos/buscar" method="post">
    <input type="text" name="nombre">
    <input type="submit" value="Buscar">
</form>
<table>
    <tr>
        <th>id</th>
        <th>nombre</th>
        <th>instructor</th>
        <th>duración</th>
    </tr>

    <% for (Curso c : cursos) {%>
    <tr>
        <td><%=c.getId()%></td>
        <td><%=c.getNombre()%></td>
        <td><%=c.getInstructor()%></td>
        <td><%=c.getDuracion()%></td>
    </tr>
    
    <%}%>

</table>
</body>
</html>
