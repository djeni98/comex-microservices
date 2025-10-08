package br.com.alura.comex.amqp;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioAutenticadoMessageDTO {
    private String token;
    private String email;
    private LocalDateTime expirationTime;

    @Override
    public String toString() {
        return "UsuarioAutenticadoMessageDTO [token=" + 
            token.substring(0, 10) + "..." +
            ", email=" + email +
            ", expirationTime=" + expirationTime.toString() +
        "]";
    }
}
