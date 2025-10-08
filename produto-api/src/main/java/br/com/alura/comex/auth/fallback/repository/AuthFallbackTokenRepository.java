package br.com.alura.comex.auth.fallback.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.alura.comex.auth.fallback.model.AuthFallbackToken;

public interface AuthFallbackTokenRepository extends JpaRepository<AuthFallbackToken, Long> {
    public AuthFallbackToken findFirstByToken(String token);
}
