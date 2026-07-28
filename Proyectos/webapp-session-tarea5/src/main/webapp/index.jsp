<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Tarea 5: ingresa tu nombre de session</title>
</head>
<body>
<h3>Tarea 5: ingresa tu nombre de session</h3>
<p>Hola <%=session.getAttribute("nombre") !=null ? session.getAttribute("nombre") : "anónimo" %> bienvenido a la tarea 5.</p>

<form action="/webapp-session-tarea5/guardar-session" method="post">
    <div>
        <label for="nombre">Ingresa tu nombre se sesión</label>
        <div>
            <input type="text" name="nombre">
        </div>
    </div>
    <div>
        <input type="submit" value="Enviar">
    </div>
</form>

</body>
</html>