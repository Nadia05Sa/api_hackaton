package iama.sipet.controller;

import iama.sipet.dto.ApiResponse;
import iama.sipet.dto.LugarTruequeDTO;
import iama.sipet.entity.LugarTruequeEntity;
import iama.sipet.service.LugarTruequeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/lugares-trueque")
public class LugaresTruequeController {

    @Autowired
    private LugarTruequeService lugarTruequeService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<LugarTruequeEntity>>> listarTodos() {
        List<LugarTruequeEntity> lugares = lugarTruequeService.findAll();
        return ResponseEntity.ok(ApiResponse.success(lugares, "Lugares de trueque obtenidos exitosamente"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LugarTruequeEntity>> obtenerPorId(@PathVariable Long id) {
        try {
            LugarTruequeEntity lugar = lugarTruequeService.findById(id)
                    .orElseThrow(() -> new RuntimeException("Lugar de trueque no encontrado"));
            return ResponseEntity.ok(ApiResponse.success(lugar));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @GetMapping("/activos")
    public ResponseEntity<ApiResponse<List<LugarTruequeEntity>>> listarActivos() {
        List<LugarTruequeEntity> lugares = lugarTruequeService.findActivos();
        return ResponseEntity.ok(ApiResponse.success(lugares));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ApiResponse<LugarTruequeEntity>> crear(@RequestBody LugarTruequeDTO dto) {
        try {
            LugarTruequeEntity lugar = lugarTruequeService.crear(dto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success(lugar, "Lugar de trueque creado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<LugarTruequeEntity>> actualizar(
            @PathVariable Long id,
            @RequestBody LugarTruequeDTO dto) {
        try {
            LugarTruequeEntity lugar = lugarTruequeService.actualizar(id, dto);
            return ResponseEntity.ok(ApiResponse.success(lugar, "Lugar de trueque actualizado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/estado")
    public ResponseEntity<ApiResponse<LugarTruequeEntity>> cambiarEstado(
            @PathVariable Long id,
            @RequestBody Map<String, Boolean> body) {
        try {
            Boolean activo = body.get("activo");
            LugarTruequeEntity lugar = lugarTruequeService.cambiarEstado(id, activo);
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
            lugarTruequeService.eliminar(id);
            return ResponseEntity.ok(ApiResponse.success(null, "Lugar de trueque eliminado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}



