package br.com.alura.comex.controller;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.alura.comex.amqp.UsuarioAutenticadoMessageDTO;
import br.com.alura.comex.dto.LoginRequestDTO;
import br.com.alura.comex.dto.TokenResponseDTO;
import br.com.alura.comex.dto.ValidateTokenResponseDTO;
import br.com.alura.comex.model.Usuario;
import br.com.alura.comex.service.AutenticacaoService;
import br.com.alura.comex.service.TokenService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class AutenticacaoController {

    @Autowired 
    private AuthenticationManager manager;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private AutenticacaoService autenticacaoService;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @PostMapping("/login")
    public ResponseEntity<?> efetuarLogin(@RequestBody @Valid LoginRequestDTO request) {
        var token = new UsernamePasswordAuthenticationToken(request.getEmail(), request.getSenha());
        var authentication = manager.authenticate(token);
        var usuario = (Usuario) authentication.getPrincipal();

        var accessToken = tokenService.gerarToken(usuario);

        UsuarioAutenticadoMessageDTO messageDTO = new UsuarioAutenticadoMessageDTO(
            accessToken,
            usuario.getEmail(),
            tokenService.getExpirationTime(accessToken)
        );
        rabbitTemplate.convertAndSend("usuario.autenticado", messageDTO);
        System.out.println(usuario.getEmail() + " autenticado com sucesso.");

        return new ResponseEntity<>(new TokenResponseDTO(accessToken), HttpStatus.OK);
    }

    @GetMapping("/token/validate")
    public ResponseEntity<?> validarToken(@RequestHeader("Authorization") String authorization) {
        ValidateTokenResponseDTO response = new ValidateTokenResponseDTO(false);
        if (authorization == null) {
            return ResponseEntity.ok(response);
        }
        
        Usuario usuario = autenticacaoService.authenticateWithToken(authorization.replace("Bearer ", ""));
        if (usuario == null) {
            return ResponseEntity.ok(response);
        }

        response.setIsValid(true);
        return ResponseEntity.ok(response);
    }
}
