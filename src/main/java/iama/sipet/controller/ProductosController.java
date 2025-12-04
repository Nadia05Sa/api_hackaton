package iama.sipet.controller;

import iama.sipet.dto.ApiResponse;
import iama.sipet.dto.ProductoDTO;
import iama.sipet.entity.ProductoEntity;
import iama.sipet.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/productos")
public class ProductosController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductoEntity>>> listarProductos() {
        List<ProductoEntity> productos = productoService.findAllDisponibles();
        return ResponseEntity.ok(ApiResponse.success(productos, "Productos obtenidos exitosamente"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductoEntity>> obtenerProducto(@PathVariable Long id) {
        try {
            ProductoEntity producto = productoService.findById(id)
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
            return ResponseEntity.ok(ApiResponse.success(producto));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @GetMapping("/usuario/{userId}")
    public ResponseEntity<ApiResponse<List<ProductoEntity>>> obtenerProductosUsuario(@PathVariable Long userId) {
        List<ProductoEntity> productos = productoService.findByUsuarioId(userId);
        return ResponseEntity.ok(ApiResponse.success(productos));
    }

    @GetMapping("/mis-productos")
    public ResponseEntity<ApiResponse<List<ProductoEntity>>> obtenerMisProductos(Authentication authentication) {
        List<ProductoEntity> productos = productoService.findMisProductos(authentication.getName());
        return ResponseEntity.ok(ApiResponse.success(productos));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProductoEntity>> crearProducto(
            @RequestBody ProductoDTO dto,
            Authentication authentication) {
        try {
            ProductoEntity producto = productoService.crear(dto, authentication.getName());
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success(producto, "Producto creado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductoEntity>> actualizarProducto(
            @PathVariable Long id,
            @RequestBody ProductoDTO dto,
            Authentication authentication) {
        try {
            ProductoEntity producto = productoService.actualizar(id, dto, authentication.getName());
            return ResponseEntity.ok(ApiResponse.success(producto, "Producto actualizado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminarProducto(
            @PathVariable Long id,
            Authentication authentication) {
        try {
            productoService.eliminar(id, authentication.getName());
            return ResponseEntity.ok(ApiResponse.success(null, "Producto eliminado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<ApiResponse<ProductoEntity>> cambiarEstado(
            @PathVariable Long id,
            @RequestBody Map<String, Boolean> body,
            Authentication authentication) {
        try {
            Boolean activo = body.get("activo");
            ProductoEntity producto = productoService.cambiarEstado(id, activo, authentication.getName());
            return ResponseEntity.ok(ApiResponse.success(producto, "Estado actualizado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}



