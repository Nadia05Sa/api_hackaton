package iama.sipet.controller;

import iama.sipet.dto.ApiResponse;
import iama.sipet.service.ResenaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/resenas")
public class ResenasController {

    @Autowired
    private ResenaService resenaService;

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminarResena(
            @PathVariable Long id,
            Authentication authentication) {
        try {
            boolean isAdmin = authentication.getAuthorities()
                    .contains(new SimpleGrantedAuthority("ROLE_ADMIN"));
            resenaService.eliminar(id, authentication.getName(), isAdmin);
            return ResponseEntity.ok(ApiResponse.success(null, "Reseña eliminada exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}



