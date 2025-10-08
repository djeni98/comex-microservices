package br.com.alura.comex.auth;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;


@Component
public class AuthClient {
    private final RestClient client;

    public AuthClient(RestClient.Builder builder, @Value("${auth.base-url}") String baseUrl) {
        this.client = builder.baseUrl(baseUrl).build();
    }

    public ValidateTokenResponseDTO validateToken(String bearerToken) {
        return client
            .get()
            .uri("/token/validate")
            .header(HttpHeaders.AUTHORIZATION, bearerToken)
            .retrieve()
            .body(ValidateTokenResponseDTO.class);
    }
    
}