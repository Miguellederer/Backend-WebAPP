package com.safgroup.SCreacionDeUsuarios.Filters;

import java.io.IOException;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import net.safgroup.java_controlls.utils.Translator;

@Component
@Order(2)
public class LanguajeFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = ((HttpServletRequest) request);
        String languaje = req.getHeader("X-Language");
        Translator.setLocate(languaje);
        chain.doFilter(request, response);
    }
}
