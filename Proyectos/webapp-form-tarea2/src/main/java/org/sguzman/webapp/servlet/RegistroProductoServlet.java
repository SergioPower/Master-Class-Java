package org.sguzman.webapp.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/crear")
public class RegistroProductoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        getServletContext().getRequestDispatcher("/form.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");

        Map<String, String> errores = new HashMap<>();

        String nombre = req.getParameter("nombre");
        String fabricante = req.getParameter("fabricante");
        String categoria = req.getParameter("categoria");
        int precio = 0;

        try {
            precio = Integer.parseInt(req.getParameter("precio"));
        } catch (NumberFormatException e) {
            errores.put("precio", "El precio debe ser un número entero");
        }

        if (fabricante.length() < 4 || fabricante.length() > 10) {
            errores.put("fabricante", "Debe tener entre 4 y 10 caracteres");
        }

        if (errores.isEmpty()) {
            try (PrintWriter out = resp.getWriter()) {
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<meta charset=\"UTF-8\">");
                out.println("<title>Resultado form</title>");
                out.println("</head>");
                out.println("<body>");
                out.println("<h1>Resultado form!</h1>");
                out.println("<ul>");
                out.println("<li>Nombre: " + nombre + "</li>");
                out.println("<li>Precio: " + precio + "</li>");
                out.println("<li>Fabricante: " + fabricante + "</li>");
                out.println("<li>Categoria: " + categoria + "</li>");
                out.println("</ul>");
                out.println("</body>");
                out.println("</html>");
            }
        } else {
            req.setAttribute("errores", errores);
            getServletContext().getRequestDispatcher("/form.jsp").forward(req, resp);
        }





    }
}
