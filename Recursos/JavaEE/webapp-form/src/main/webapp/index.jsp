<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@page import="java.util.Map" %>
<%
    Map<String, String> errores = (Map<String, String>) request.getAttribute("errores");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Formulario de usuarios</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet"
          integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <style>
        .form-label-custom {
            font-size: 1.1rem;
            font-weight: 600;
        }
    </style>
</head>
<body>
<main class="container-lg py-4">
    <h1 class="text-center mb-4 pl-4">Formulario de usuarios</h1>
    <%
        if (errores != null && !errores.isEmpty()) {
    %>

    <ul>
        <% for (String error : errores.values()) { %>
        <li><%=error%>
        </li>
        <%}%>
    </ul>

    <%}%>

    <form action="/webapp-form/registro" method="post">

        <table class="table w-75 mx-auto">
            <colgroup>
                <col style="width: 30%;">
                <col style="width: 70%;">
            </colgroup>
            <tr class="mb-4">
                <td><label for="username" class="col-form-label form-label-custom">Usuario</label></td>
                <td><input type="text" name="username" id="username" class="form-control" value="${param.username}">
                    <%
                        if (errores != null && errores.containsKey("username")) {
                            out.print("<small style='color:red; '>" + errores.get("username") + "</small>");
                        }
                    %></td>
            </tr>
            <tr class="mb-4">
                <td><label for="password" class="col-form-label form-label-custom">Password</label></td>
                <td><input type="password" name="password" id="password" class="form-control">
                    <%
                        if (errores != null && errores.containsKey("password")) {
                            out.print("<small style='color:red; '>" + errores.get("password") + "</small>");
                        }
                    %></td>

            </tr>
            <tr class="mb-4">
                <td><label for="email" class="col-form-label form-label-custom">Email</label></td>
                <td><input type="email" name="email" id="email" class="form-control" value="${param.email}"><%
                    if (errores != null && errores.containsKey("email")) {
                        out.print("<small style='color:red; '>" + errores.get("email") + "</small>");
                    }
                %></td>
            </tr>
            <tr class="mb-4">
                <td><label for="pais" class="col-form-label form-label-custom">País</label></td>
                <td><select name="pais" id="pais" class="form-select">
                    <option value="">----- seleccionar -----</option>
                    <option value="ES" ${param.pais.equals("ES") ? "selected" : ""}>España</option>
                    <option value="MX" ${param.pais.equals("MX") ? "selected" : ""}>México</option>
                    <option value="CL" ${param.pais.equals("CL") ? "selected" : ""}>Chile</option>
                    <option value="AR" ${param.pais.equals("AR") ? "selected" : ""}>Argentina</option>
                    <option value="PE" ${param.pais.equals("PE") ? "selected" : ""}>Péru</option>
                    <option value="CO" ${param.pais.equals("CO") ? "selected" : ""}>Colombia</option>
                    <option value="VE" ${param.pais.equals("VE") ? "selected" : ""}>Venezuela</option>

                </select>
                    <%
                        if (errores != null && errores.containsKey("pais")) {
                            out.print("<small style='color:red; '>" + errores.get("pais") + "</small>");
                        }
                    %>
                </td>
            </tr>
            <tr class="mb-4">
                <td><label for="lenguajes" class="col-form-label form-label-custom">Lenguajes</label></td>
                <td>
                    <select name="lenguajes" id="lenguajes" multiple class="form-select">
                        <option value="java" ${paramValues.lenguajes.stream().anyMatch(v -> v.equals("java")).get() ? "selected" : ""}>Java</option>
                        <option value="jakartaee" ${paramValues.lenguajes.stream().anyMatch(v -> v.equals("jakartaee")).get() ? "selected" : ""}>Jakarta EE9</option>
                        <option value="spring" ${paramValues.lenguajes.stream().anyMatch(v -> v.equals("spring")).get() ? "selected" : ""}>Spring Boot</option>
                        <option value="js" ${paramValues.lenguajes.stream().anyMatch(v -> v.equals("js")).get() ? "selected" : ""}>JavaScript</option>
                        <option value="angular" ${paramValues.lenguajes.stream().anyMatch(v -> v.equals("angular")).get() ? "selected" : ""}>Angular</option>
                        <option value="react" ${paramValues.lenguajes.stream().anyMatch(v -> v.equals("react")).get() ? "selected" : ""}>React</option>
                    </select>
                    <%
                        if (errores != null && errores.containsKey("lenguajes")) {
                            out.print("<small style='color:red; '>" + errores.get("lenguajes") + "</small>");
                        }
                    %>
                </td>
            </tr>
            <tr class="mb-4">
                <td><label class="col-form-label form-label-custom">Roles</label></td>
                <td>
                    <div class="row">
                        <div class="col">
                            <div class="form-check">
                                <input type="checkbox" class="form-check-input" name="roles" value="ROLE_ADMIN"
                                ${paramValues.roles.stream().anyMatch(v -> v.equals("ROLE_ADMIN")).get() ? "checked" : ""}
                                >
                                <label class="form-check-label">Administrador</label>
                            </div>
                        </div>

                        <div class="col">
                            <div class="form-check">
                                <input type="checkbox" class="form-check-input" name="roles" value="ROLE_USER"
                                ${paramValues.roles.stream().anyMatch(v -> v.equals("ROLE_USER")).get() ? "checked" : ""}
                                >
                                <label class="form-check-label">Usuario</label>
                            </div>
                        </div>

                        <div class="col">
                            <div class="form-check">
                                <input type="checkbox" class="form-check-input" name="roles" value="ROLE_MODERATOR"
                                ${paramValues.roles.stream().anyMatch(v -> v.equals("ROLE_MODERATOR")).get() ? "checked" : ""}
                                >
                                <label class="form-check-label">Moderador</label>
                            </div>
                        </div>
                    </div>
                    <%
                        if (errores != null && errores.containsKey("roles")) {
                            out.print("<small style='color:red; '>" + errores.get("roles") + "</small>");
                        }
                    %>
                </td>
            </tr>
            <tr class="mb-4">
                <td><label class="col-form-label form-label-custom">Idiomas</label></td>
                <td>
                    <div class="row">
                        <div class="col">
                            <div class="form-check">
                                <input type="radio" class="form-check-input" name="idioma" id="es" ${param.pais.equals("es") ? "checked" : ""}>
                                <label class="form-check-label" for="es">Español</label>
                            </div>
                        </div>

                        <div class="col">
                            <div class="form-check">
                                <input type="radio" class="form-check-input" name="idioma" id="en" ${param.pais.equals("en") ? "checked" : ""}>
                                <label class="form-check-label" for="en">Inglés</label>
                            </div>
                        </div>

                        <div class="col">
                            <div class="form-check">
                                <input type="radio" class="form-check-input" name="idioma" id="fr" ${param.pais.equals("fr") ? "checked" : ""}>
                                <label class="form-check-label" for="fr">Francés</label>
                            </div>
                        </div>
                    </div>
                    <%
                        if (errores != null && errores.containsKey("idioma")) {
                            out.print("<small style='color:red; '>" + errores.get("idioma") + "</small>");
                        }
                    %>
                </td>

            </tr>
            <tr>
                <td>
                    <label for="habilitar" lass="col-form-label form-label-custom">Habilitar</label>
                </td>
                <td>
                    <div class="form-check">
                        <input
                                type="checkbox"
                                name="habilitar"
                                id="habilitar"
                                checked
                                class="form-check-input">
                    </div>
                </td>
            </tr>


            <tr class="mb-4">
                <td colspan="2" class="text-center">
                    <input type="submit" value="Enviar" class="btn btn-primary btn-lg w-50">
                </td>
            </tr>
            <tr class="mb-4">
                <input type="hidden" name="secreto" value="12345">
            </tr>

        </table>


    </form>
</main>
</body>
</html>