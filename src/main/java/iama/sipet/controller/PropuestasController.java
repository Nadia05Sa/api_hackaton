package iama.sipet.controller;

import iama.sipet.dto.ApiResponse;
import iama.sipet.dto.PropuestaDTO;
import iama.sipet.entity.PropuestaTruequeEntity;
import iama.sipet.service.PropuestaTruequeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/propuestas")
public class PropuestasController {

    @Autowired
    private PropuestaTruequeService propuestaService;

    @GetMapping("/recibidas")
    public ResponseEntity<ApiResponse<List<PropuestaTruequeEntity>>> obtenerRecibidas(Authentication authentication) {
        List<PropuestaTruequeEntity> propuestas = propuestaService.getPropuestasRecibidas(authentication.getName());
        return ResponseEntity.ok(ApiResponse.success(propuestas, "Propuestas recibidas obtenidas exitosamente"));
    }

    @GetMapping("/enviadas")
    public ResponseEntity<ApiResponse<List<PropuestaTruequeEntity>>> obtenerEnviadas(Authentication authentication) {
        List<PropuestaTruequeEntity> propuestas = propuestaService.getPropuestasEnviadas(authentication.getName());
        return ResponseEntity.ok(ApiResponse.success(propuestas, "Propuestas enviadas obtenidas exitosamente"));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PropuestaTruequeEntity>> crearPropuesta(
            @RequestBody PropuestaDTO dto,
            Authentication authentication) {
        try {
            PropuestaTruequeEntity propuesta = propuestaService.crear(dto, authentication.getName());
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success(propuesta, "Propuesta creada exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PutMapping("/{id}/aceptar")
    public ResponseEntity<ApiResponse<PropuestaTruequeEntity>> aceptarPropuesta(
            @PathVariable Long id,
            Authentication authentication) {
        try {
            PropuestaTruequeEntity propuesta = propuestaService.aceptar(id, authentication.getName());
            return ResponseEntity.ok(ApiResponse.success(propuesta, "Propuesta aceptada exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PutMapping("/{id}/rechazar")
    public ResponseEntity<ApiResponse<PropuestaTruequeEntity>> rechazarPropuesta(
            @PathVariable Long id,
            Authentication authentication) {
        try {
            PropuestaTruequeEntity propuesta = propuestaService.rechazar(id, authentication.getName());
            return ResponseEntity.ok(ApiResponse.success(propuesta, "Propuesta rechazada exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> cancelarPropuesta(
            @PathVariable Long id,
            Authentication authentication) {
        try {
            propuestaService.cancelar(id, authentication.getName());
            return ResponseEntity.ok(ApiResponse.success(null, "Propuesta cancelada exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}



