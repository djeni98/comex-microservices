package br.com.alura.comex.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.alura.comex.amqp.UsuarioAutenticadoMessageDTO;
import br.com.alura.comex.auth.fallback.model.AuthFallbackToken;
import br.com.alura.comex.auth.fallback.repository.AuthFallbackTokenRepository;

@Service
public class AuthService {

    @Autowired
    private AuthFallbackTokenRepository repository;

    public void saveUsuarioAutenticado(UsuarioAutenticadoMessageDTO messageDTO) {
        AuthFallbackToken fallbackToken = new AuthFallbackToken(null, messageDTO.getToken(), messageDTO.getEmail(), messageDTO.getExpirationTime());
        repository.save(fallbackToken);
    }
}


