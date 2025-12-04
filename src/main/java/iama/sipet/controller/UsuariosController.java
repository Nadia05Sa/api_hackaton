package iama.sipet.controller;

import iama.sipet.dto.ApiResponse;
import iama.sipet.dto.UsuarioDTO;
import iama.sipet.dto.UsuarioUpdateDTO;
import iama.sipet.entity.UsuarioEntity;
import iama.sipet.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/usuarios")
public class UsuariosController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UsuarioDTO>> obtenerPerfil(@PathVariable Long id) {
        try {
            UsuarioEntity usuario = usuarioService.findById(id)
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            return ResponseEntity.ok(ApiResponse.success(usuarioService.toDTO(usuario)));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UsuarioDTO>> actualizarPerfil(
            @PathVariable Long id,
            @RequestBody UsuarioUpdateDTO dto,
            Authentication authentication) {
        try {
            // Verificar que el usuario está actualizando su propio perfil
            UsuarioEntity usuario = usuarioService.findById(id)
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            
            if (!usuario.getUsername().equals(authentication.getName())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(ApiResponse.error("No tienes permiso para actualizar este perfil"));
            }
            
            UsuarioEntity actualizado = usuarioService.update(id, dto);
            return ResponseEntity.ok(ApiResponse.success(usuarioService.toDTO(actualizado), "Perfil actualizado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PutMapping("/{id}/foto")
    public ResponseEntity<ApiResponse<UsuarioDTO>> actualizarFoto(
            @PathVariable Long id,
            @RequestBody Map<String, String> body,
            Authentication authentication) {
        try {
            UsuarioEntity usuario = usuarioService.findById(id)
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            
            if (!usuario.getUsername().equals(authentication.getName())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(ApiResponse.error("No tienes permiso para actualizar esta foto"));
            }
            
            String foto = body.get("foto");
            UsuarioEntity actualizado = usuarioService.updateFoto(id, foto);
            return ResponseEntity.ok(ApiResponse.success(usuarioService.toDTO(actualizado), "Foto actualizada exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PutMapping("/password/{username}/{newPassword}")
    public ResponseEntity<ApiResponse<Void>> cambiarPassword(
            @PathVariable String username,
            @PathVariable String newPassword) {
        try {
            usuarioService.cambiarPassword(username, newPassword);
            return ResponseEntity.ok(ApiResponse.success(null, "Contraseña actualizada exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}



