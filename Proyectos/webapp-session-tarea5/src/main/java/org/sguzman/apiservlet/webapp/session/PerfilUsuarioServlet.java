package org.sguzman.apiservlet.webapp.session;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/perfil-usuario")
public class PerfilUsuarioServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();

        String nombre = (String) session.getAttribute("nombre");

        resp.setContentType("text/html;charset=UTF-8");

        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Perfil Usuario</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h2>Perfil del usuario " + nombre +"</h2>");
        out.println("<p>Username: " + nombre + "</p>");
        out.println("<a href='" + req.getContextPath() + "/index.jsp'>Volver al inicio</a>");
        out.println("</body>");
        out.println("</html>");
    }
}
