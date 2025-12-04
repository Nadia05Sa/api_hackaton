package iama.sipet.service;

import iama.sipet.dto.EstadisticasResumenDTO;
import iama.sipet.entity.PropuestaTruequeEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EstadisticasService {

    @Autowired
    private PropuestaTruequeService propuestaTruequeService;

    @Autowired
    private ProductoService productoService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private LugarTuristicoService lugarTuristicoService;

    @Autowired
    private LugarTruequeService lugarTruequeService;

    public EstadisticasResumenDTO getResumen() {
        return EstadisticasResumenDTO.builder()
                .totalTrueques(propuestaTruequeService.countTotal())
                .truequesCompletados(propuestaTruequeService.countByEstado("COMPLETADA") + 
                                    propuestaTruequeService.countByEstado("ACEPTADA"))
                .truequesPendientes(propuestaTruequeService.countByEstado("PENDIENTE"))
                .totalProductos(productoService.countProductos())
                .totalUsuarios(usuarioService.countUsuarios())
                .totalLugaresTuristicos(lugarTuristicoService.countActivos())
                .totalLugaresTrueque(lugarTruequeService.countActivos())
                .build();
    }

    public List<Map<String, Object>> getTruequesPorMes() {
        List<Object[]> datos = propuestaTruequeService.getTruequesPorMes();
        List<Map<String, Object>> resultado = new ArrayList<>();
        
        for (Object[] fila : datos) {
            Map<String, Object> item = new HashMap<>();
            item.put("mes", fila[0]);
            item.put("anio", fila[1]);
            item.put("cantidad", fila[2]);
            resultado.add(item);
        }
        
        return resultado;
    }

    public List<Map<String, Object>> getCategoriasPopulares() {
        List<Object[]> datos = productoService.getCategoriasPopulares();
        List<Map<String, Object>> resultado = new ArrayList<>();
        
        for (Object[] fila : datos) {
            Map<String, Object> item = new HashMap<>();
            item.put("categoria", fila[0]);
            item.put("cantidad", fila[1]);
            resultado.add(item);
        }
        
        return resultado;
    }

    public List<Map<String, Object>> getLugaresActivos() {
        List<Object[]> datos = lugarTruequeService.getLugaresConMasTrueques();
        List<Map<String, Object>> resultado = new ArrayList<>();
        
        for (Object[] fila : datos) {
            Map<String, Object> item = new HashMap<>();
            item.put("lugar", fila[0]);
            item.put("trueques", fila[1]);
            resultado.add(item);
        }
        
        return resultado;
    }

    public List<PropuestaTruequeEntity> getUltimosTrueques() {
        return propuestaTruequeService.getUltimosTrueques();
    }
}



