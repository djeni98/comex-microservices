package br.com.alura.comex.amqp;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class UsuarioListener {
    
    @RabbitListener(queues = "usuario.autenticado")
    public void recebeMensagem(UsuarioAutenticadoMessageDTO messageDTO) {
        System.out.println("Mensagem recebida: " + messageDTO.toString());
    }
}
