package org.sguzman.apiservlet.webapp.headers.filters;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;

import java.io.IOException;

@WebFilter("/*")
public class TiempoTranscurridoFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        long inicio = System.currentTimeMillis();

        chain.doFilter(request, response);

        long fin = System.currentTimeMillis();

        long tiempo = fin - inicio;

        System.out.println("El tiempo de carga de la página es de " + tiempo + " milisegundos.");
    }
}
