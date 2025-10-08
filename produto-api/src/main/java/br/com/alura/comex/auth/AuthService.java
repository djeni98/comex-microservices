package br.com.alura.comex.auth;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.alura.comex.amqp.UsuarioAutenticadoMessageDTO;
import br.com.alura.comex.auth.fallback.model.AuthFallbackToken;
import br.com.alura.comex.auth.fallback.repository.AuthFallbackTokenRepository;

@Service
public class AuthService {
    
    @Autowired
    private AuthClient authClient;

    @Autowired
    private AuthFallbackTokenRepository repository;

    public Boolean validateToken(String bearerToken) {
        try {
            ValidateTokenResponseDTO response = authClient.validateToken(bearerToken);
            return response.getIsValid();
        } catch (Exception e) {
            System.out.println("Erro: " + e.getLocalizedMessage());
            System.out.println("Usando Fallback de autenticação...");
            return validateFallbackToken(bearerToken.replace("Bearer ", ""));
        }
    }

    private Boolean validateFallbackToken(String token) {
        AuthFallbackToken fallbackToken = repository.findFirstByToken(token);
        if (fallbackToken == null) {
            return false;
        }

        LocalDateTime tokenExpirationTime = fallbackToken.getExpirationTime();
        return tokenExpirationTime.isAfter(LocalDateTime.now());
    }

    public void saveUsuarioAutenticado(UsuarioAutenticadoMessageDTO messageDTO) {
        AuthFallbackToken fallbackToken = new AuthFallbackToken(null, messageDTO.getToken(), messageDTO.getEmail(), messageDTO.getExpirationTime());
        repository.save(fallbackToken);
    }
}


