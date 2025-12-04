package iama.sipet.controller;

import iama.sipet.dto.ApiResponse;
import iama.sipet.dto.LoginRequest;
import iama.sipet.dto.LoginResponse;
import iama.sipet.dto.RegistroRequest;
import iama.sipet.dto.UsuarioDTO;
import iama.sipet.entity.UsuarioEntity;
import iama.sipet.security.JwtTokenProvider;
import iama.sipet.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody LoginRequest loginRequest) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsuario(),
                            loginRequest.getPassword()
                    )
            );

            UsuarioEntity usuario = usuarioService.findByUsername(loginRequest.getUsuario())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

            String token = jwtTokenProvider.generateToken(usuario.getUsername(), usuario.getRol());

            LoginResponse response = LoginResponse.builder()
                    .token(token)
                    .userId(usuario.getId())
                    .username(usuario.getUsername())
                    .nombre(usuario.getNombre())
                    .rol(usuario.getRol())
                    .foto(usuario.getFoto())
                    .build();

            return ResponseEntity.ok(ApiResponse.success(response, "Inicio de sesión exitoso"));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(ApiResponse.error("Credenciales incorrectas"));
        }
    }

    @GetMapping("/{usuario}")
    public ResponseEntity<ApiResponse<Map<String, String>>> solicitarRecuperacion(@PathVariable String usuario) {
        try {
            String token = usuarioService.generarTokenRecuperacion(usuario);
            Map<String, String> data = new HashMap<>();
            data.put("message", "Token de recuperación generado");
            data.put("token", token); // En producción, enviar por email
            return ResponseEntity.ok(ApiResponse.success(data, "Token de recuperación generado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @GetMapping("/token/{token}")
    public ResponseEntity<ApiResponse<Map<String, Boolean>>> validarToken(@PathVariable String token) {
        boolean valido = usuarioService.validarTokenRecuperacion(token);
        Map<String, Boolean> data = new HashMap<>();
        data.put("valido", valido);
        
        if (valido) {
            return ResponseEntity.ok(ApiResponse.success(data, "Token válido"));
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Token inválido o expirado"));
        }
    }

    @PostMapping("/registro")
    public ResponseEntity<ApiResponse<UsuarioDTO>> registro(@RequestBody RegistroRequest registroRequest) {
        try {
            UsuarioEntity usuario = usuarioService.registrar(registroRequest);
            UsuarioDTO usuarioDTO = usuarioService.toDTO(usuario);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success(usuarioDTO, "Usuario registrado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}

