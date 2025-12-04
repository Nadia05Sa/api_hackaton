package iama.sipet.controller;

import iama.sipet.dto.ApiResponse;
import iama.sipet.dto.CatalogoDTO;
import iama.sipet.entity.*;
import iama.sipet.service.CatalogoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/catalogos")
public class CatalogosController {

    @Autowired
    private CatalogoService catalogoService;

    // ==================== CATEGORÍAS DE PRODUCTOS ====================

    @GetMapping("/categorias")
    public ResponseEntity<ApiResponse<List<CategoriaProductoEntity>>> listarCategorias() {
        List<CategoriaProductoEntity> categorias = catalogoService.findAllCategorias();
        return ResponseEntity.ok(ApiResponse.success(categorias));
    }

    @GetMapping("/categorias/activas")
    public ResponseEntity<ApiResponse<List<CategoriaProductoEntity>>> listarCategoriasActivas() {
        List<CategoriaProductoEntity> categorias = catalogoService.findCategoriasActivas();
        return ResponseEntity.ok(ApiResponse.success(categorias));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/categorias")
    public ResponseEntity<ApiResponse<CategoriaProductoEntity>> crearCategoria(@RequestBody CatalogoDTO dto) {
        try {
            CategoriaProductoEntity categoria = catalogoService.crearCategoria(dto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success(categoria, "Categoría creada exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/categorias/{id}")
    public ResponseEntity<ApiResponse<CategoriaProductoEntity>> actualizarCategoria(
            @PathVariable Long id,
            @RequestBody CatalogoDTO dto) {
        try {
            CategoriaProductoEntity categoria = catalogoService.actualizarCategoria(id, dto);
            return ResponseEntity.ok(ApiResponse.success(categoria, "Categoría actualizada exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/categorias/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminarCategoria(@PathVariable Long id) {
        try {
            catalogoService.eliminarCategoria(id);
            return ResponseEntity.ok(ApiResponse.success(null, "Categoría eliminada exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // ==================== ESTADOS DE PRODUCTO ====================

    @GetMapping("/estados-producto")
    public ResponseEntity<ApiResponse<List<EstadoProductoEntity>>> listarEstados() {
        List<EstadoProductoEntity> estados = catalogoService.findAllEstados();
        return ResponseEntity.ok(ApiResponse.success(estados));
    }

    @GetMapping("/estados-producto/activos")
    public ResponseEntity<ApiResponse<List<EstadoProductoEntity>>> listarEstadosActivos() {
        List<EstadoProductoEntity> estados = catalogoService.findEstadosActivos();
        return ResponseEntity.ok(ApiResponse.success(estados));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/estados-producto")
    public ResponseEntity<ApiResponse<EstadoProductoEntity>> crearEstado(@RequestBody CatalogoDTO dto) {
        try {
            EstadoProductoEntity estado = catalogoService.crearEstado(dto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success(estado, "Estado creado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/estados-producto/{id}")
    public ResponseEntity<ApiResponse<EstadoProductoEntity>> actualizarEstado(
            @PathVariable Long id,
            @RequestBody CatalogoDTO dto) {
        try {
            EstadoProductoEntity estado = catalogoService.actualizarEstado(id, dto);
            return ResponseEntity.ok(ApiResponse.success(estado, "Estado actualizado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/estados-producto/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminarEstado(@PathVariable Long id) {
        try {
            catalogoService.eliminarEstado(id);
            return ResponseEntity.ok(ApiResponse.success(null, "Estado eliminado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // ==================== TIPOS DE LUGAR TRUEQUE ====================

    @GetMapping("/tipos-lugar-trueque")
    public ResponseEntity<ApiResponse<List<TipoLugarTruequeEntity>>> listarTiposLugarTrueque() {
        List<TipoLugarTruequeEntity> tipos = catalogoService.findAllTiposLugarTrueque();
        return ResponseEntity.ok(ApiResponse.success(tipos));
    }

    @GetMapping("/tipos-lugar-trueque/activos")
    public ResponseEntity<ApiResponse<List<TipoLugarTruequeEntity>>> listarTiposLugarTruequeActivos() {
        List<TipoLugarTruequeEntity> tipos = catalogoService.findTiposLugarTruequeActivos();
        return ResponseEntity.ok(ApiResponse.success(tipos));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/tipos-lugar-trueque")
    public ResponseEntity<ApiResponse<TipoLugarTruequeEntity>> crearTipoLugarTrueque(@RequestBody CatalogoDTO dto) {
        try {
            TipoLugarTruequeEntity tipo = catalogoService.crearTipoLugarTrueque(dto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success(tipo, "Tipo creado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/tipos-lugar-trueque/{id}")
    public ResponseEntity<ApiResponse<TipoLugarTruequeEntity>> actualizarTipoLugarTrueque(
            @PathVariable Long id,
            @RequestBody CatalogoDTO dto) {
        try {
            TipoLugarTruequeEntity tipo = catalogoService.actualizarTipoLugarTrueque(id, dto);
            return ResponseEntity.ok(ApiResponse.success(tipo, "Tipo actualizado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/tipos-lugar-trueque/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminarTipoLugarTrueque(@PathVariable Long id) {
        try {
            catalogoService.eliminarTipoLugarTrueque(id);
            return ResponseEntity.ok(ApiResponse.success(null, "Tipo eliminado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // ==================== CATEGORÍAS TURÍSTICAS ====================

    @GetMapping("/categorias-turisticas")
    public ResponseEntity<ApiResponse<List<CategoriaTuristicaEntity>>> listarCategoriasTuristicas() {
        List<CategoriaTuristicaEntity> categorias = catalogoService.findAllCategoriasTuristicas();
        return ResponseEntity.ok(ApiResponse.success(categorias));
    }

    @GetMapping("/categorias-turisticas/activas")
    public ResponseEntity<ApiResponse<List<CategoriaTuristicaEntity>>> listarCategoriasTuristicasActivas() {
        List<CategoriaTuristicaEntity> categorias = catalogoService.findCategoriasTuristicasActivas();
        return ResponseEntity.ok(ApiResponse.success(categorias));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/categorias-turisticas")
    public ResponseEntity<ApiResponse<CategoriaTuristicaEntity>> crearCategoriaTuristica(@RequestBody CatalogoDTO dto) {
        try {
            CategoriaTuristicaEntity categoria = catalogoService.crearCategoriaTuristica(dto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success(categoria, "Categoría turística creada exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/categorias-turisticas/{id}")
    public ResponseEntity<ApiResponse<CategoriaTuristicaEntity>> actualizarCategoriaTuristica(
            @PathVariable Long id,
            @RequestBody CatalogoDTO dto) {
        try {
            CategoriaTuristicaEntity categoria = catalogoService.actualizarCategoriaTuristica(id, dto);
            return ResponseEntity.ok(ApiResponse.success(categoria, "Categoría turística actualizada exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/categorias-turisticas/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminarCategoriaTuristica(@PathVariable Long id) {
        try {
            catalogoService.eliminarCategoriaTuristica(id);
            return ResponseEntity.ok(ApiResponse.success(null, "Categoría turística eliminada exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}



