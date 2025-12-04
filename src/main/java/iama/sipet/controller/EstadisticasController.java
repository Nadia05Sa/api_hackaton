package iama.sipet.controller;

import iama.sipet.dto.ApiResponse;
import iama.sipet.dto.EstadisticasResumenDTO;
import iama.sipet.entity.PropuestaTruequeEntity;
import iama.sipet.service.EstadisticasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/estadisticas")
@PreAuthorize("hasRole('ADMIN')")
public class EstadisticasController {

    @Autowired
    private EstadisticasService estadisticasService;

    @GetMapping("/resumen")
    public ResponseEntity<ApiResponse<EstadisticasResumenDTO>> obtenerResumen() {
        EstadisticasResumenDTO resumen = estadisticasService.getResumen();
        return ResponseEntity.ok(ApiResponse.success(resumen, "Resumen obtenido exitosamente"));
    }

    @GetMapping("/trueques-por-mes")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> obtenerTruequesPorMes() {
        List<Map<String, Object>> datos = estadisticasService.getTruequesPorMes();
        return ResponseEntity.ok(ApiResponse.success(datos, "Trueques por mes obtenidos exitosamente"));
    }

    @GetMapping("/categorias-populares")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> obtenerCategoriasPopulares() {
        List<Map<String, Object>> datos = estadisticasService.getCategoriasPopulares();
        return ResponseEntity.ok(ApiResponse.success(datos, "Categorías populares obtenidas exitosamente"));
    }

    @GetMapping("/lugares-activos")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> obtenerLugaresActivos() {
        List<Map<String, Object>> datos = estadisticasService.getLugaresActivos();
        return ResponseEntity.ok(ApiResponse.success(datos, "Lugares activos obtenidos exitosamente"));
    }

    @GetMapping("/ultimos-trueques")
    public ResponseEntity<ApiResponse<List<PropuestaTruequeEntity>>> obtenerUltimosTrueques() {
        List<PropuestaTruequeEntity> trueques = estadisticasService.getUltimosTrueques();
        return ResponseEntity.ok(ApiResponse.success(trueques, "Últimos trueques obtenidos exitosamente"));
    }
}



