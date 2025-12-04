package iama.sipet.controller;

import iama.sipet.dto.ApiResponse;
import iama.sipet.dto.LugarTuristicoDTO;
import iama.sipet.dto.ResenaDTO;
import iama.sipet.entity.LugarTuristicoEntity;
import iama.sipet.entity.ResenaEntity;
import iama.sipet.service.LugarTuristicoService;
import iama.sipet.service.ResenaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/lugares-turisticos")
public class LugaresTuristicosController {

    @Autowired
    private LugarTuristicoService lugarTuristicoService;

    @Autowired
    private ResenaService resenaService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<LugarTuristicoEntity>>> listarTodos() {
        List<LugarTuristicoEntity> lugares = lugarTuristicoService.findAll();
        return ResponseEntity.ok(ApiResponse.success(lugares, "Lugares turísticos obtenidos exitosamente"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LugarTuristicoEntity>> obtenerPorId(@PathVariable Long id) {
        try {
            LugarTuristicoEntity lugar = lugarTuristicoService.findById(id)
                    .orElseThrow(() -> new RuntimeException("Lugar turístico no encontrado"));
            return ResponseEntity.ok(ApiResponse.success(lugar));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @GetMapping("/activos")
    public ResponseEntity<ApiResponse<List<LugarTuristicoEntity>>> listarActivos() {
        List<LugarTuristicoEntity> lugares = lugarTuristicoService.findActivos();
        return ResponseEntity.ok(ApiResponse.success(lugares));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ApiResponse<LugarTuristicoEntity>> crear(@RequestBody LugarTuristicoDTO dto) {
        try {
            LugarTuristicoEntity lugar = lugarTuristicoService.crear(dto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success(lugar, "Lugar turístico creado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<LugarTuristicoEntity>> actualizar(
            @PathVariable Long id,
            @RequestBody LugarTuristicoDTO dto) {
        try {
            LugarTuristicoEntity lugar = lugarTuristicoService.actualizar(id, dto);
            return ResponseEntity.ok(ApiResponse.success(lugar, "Lugar turístico actualizado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/estado")
    public ResponseEntity<ApiResponse<LugarTuristicoEntity>> cambiarEstado(
            @PathVariable Long id,
            @RequestBody Map<String, Boolean> body) {
        try {
            Boolean activo = body.get("activo");
            LugarTuristicoEntity lugar = lugarTuristicoService.cambiarEstado(id, activo);
            return ResponseEntity.ok(ApiResponse.success(lugar, "Estado actualizado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        try {
            lugarTuristicoService.eliminar(id);
            return ResponseEntity.ok(ApiResponse.success(null, "Lugar turístico eliminado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // ==================== RESEÑAS ====================

    @GetMapping("/{id}/resenas")
    public ResponseEntity<ApiResponse<List<ResenaEntity>>> obtenerResenas(@PathVariable Long id) {
        List<ResenaEntity> resenas = resenaService.findByLugarTuristicoId(id);
        return ResponseEntity.ok(ApiResponse.success(resenas, "Reseñas obtenidas exitosamente"));
    }

    @PostMapping("/{id}/resenas")
    public ResponseEntity<ApiResponse<ResenaEntity>> crearResena(
            @PathVariable Long id,
            @RequestBody ResenaDTO dto,
            Authentication authentication) {
        try {
            ResenaEntity resena = resenaService.crear(id, dto, authentication.getName());
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success(resena, "Reseña creada exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}



