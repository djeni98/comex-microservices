package br.com.alura.comex.amqp;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import br.com.alura.comex.auth.AuthService;

@Component
public class UsuarioListener {

    @Autowired
    private AuthService authService;
    
    @RabbitListener(queues = "usuario.autenticado")
    public void recebeMensagem(UsuarioAutenticadoMessageDTO messageDTO) {
        System.out.println("Mensagem recebida: " + messageDTO.toString());
        authService.saveUsuarioAutenticado(messageDTO);
    }
}
