package br.com.alura.comex.configuration;

import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import br.com.alura.comex.auth.AuthClient;
import br.com.alura.comex.auth.ValidateTokenResponseDTO;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    @Autowired
    private AuthClient authClient;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String bearerToken = request.getHeader(HttpHeaders.AUTHORIZATION);

        try {
            ValidateTokenResponseDTO validationToken = authClient.validateToken(bearerToken);

            if (validationToken.getIsValid()) {
                System.out.println("Token recebido é valido!");
                filterChain.doFilter(request, response);
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Token recebido é INVÁLIDO");

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("text/plain;charset=UTF-8");
        response.getWriter().write("Token inválido");
    }
}
