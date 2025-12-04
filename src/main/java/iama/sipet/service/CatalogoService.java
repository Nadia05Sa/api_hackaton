package iama.sipet.service;

import iama.sipet.dto.CatalogoDTO;
import iama.sipet.entity.*;
import iama.sipet.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CatalogoService {

    @Autowired
    private CategoriaProductoRepository categoriaProductoRepository;

    @Autowired
    private EstadoProductoRepository estadoProductoRepository;

    @Autowired
    private TipoLugarTruequeRepository tipoLugarTruequeRepository;

    @Autowired
    private CategoriaTuristicaRepository categoriaTuristicaRepository;

    // ==================== CATEGORÍAS DE PRODUCTO ====================
    public List<CategoriaProductoEntity> findAllCategorias() {
        return categoriaProductoRepository.findAllByOrderByNombreAsc();
    }

    public List<CategoriaProductoEntity> findCategoriasActivas() {
        return categoriaProductoRepository.findByActivoTrueOrderByNombreAsc();
    }

    @Transactional
    public CategoriaProductoEntity crearCategoria(CatalogoDTO dto) {
        CategoriaProductoEntity categoria = CategoriaProductoEntity.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .activo(dto.getActivo() != null ? dto.getActivo() : true)
                .build();
        return categoriaProductoRepository.save(categoria);
    }

    @Transactional
    public CategoriaProductoEntity actualizarCategoria(Long id, CatalogoDTO dto) {
        CategoriaProductoEntity categoria = categoriaProductoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        if (dto.getNombre() != null) categoria.setNombre(dto.getNombre());
        if (dto.getDescripcion() != null) categoria.setDescripcion(dto.getDescripcion());
        if (dto.getActivo() != null) categoria.setActivo(dto.getActivo());
        return categoriaProductoRepository.save(categoria);
    }

    @Transactional
    public void eliminarCategoria(Long id) {
        categoriaProductoRepository.deleteById(id);
    }

    // ==================== ESTADOS DE PRODUCTO ====================
    public List<EstadoProductoEntity> findAllEstados() {
        return estadoProductoRepository.findAllByOrderByNombreAsc();
    }

    public List<EstadoProductoEntity> findEstadosActivos() {
        return estadoProductoRepository.findByActivoTrueOrderByNombreAsc();
    }

    @Transactional
    public EstadoProductoEntity crearEstado(CatalogoDTO dto) {
        EstadoProductoEntity estado = EstadoProductoEntity.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .activo(dto.getActivo() != null ? dto.getActivo() : true)
                .build();
        return estadoProductoRepository.save(estado);
    }

    @Transactional
    public EstadoProductoEntity actualizarEstado(Long id, CatalogoDTO dto) {
        EstadoProductoEntity estado = estadoProductoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estado no encontrado"));
        if (dto.getNombre() != null) estado.setNombre(dto.getNombre());
        if (dto.getDescripcion() != null) estado.setDescripcion(dto.getDescripcion());
        if (dto.getActivo() != null) estado.setActivo(dto.getActivo());
        return estadoProductoRepository.save(estado);
    }

    @Transactional
    public void eliminarEstado(Long id) {
        estadoProductoRepository.deleteById(id);
    }

    // ==================== TIPOS DE LUGAR TRUEQUE ====================
    public List<TipoLugarTruequeEntity> findAllTiposLugarTrueque() {
        return tipoLugarTruequeRepository.findAllByOrderByNombreAsc();
    }

    public List<TipoLugarTruequeEntity> findTiposLugarTruequeActivos() {
        return tipoLugarTruequeRepository.findByActivoTrueOrderByNombreAsc();
    }

    @Transactional
    public TipoLugarTruequeEntity crearTipoLugarTrueque(CatalogoDTO dto) {
        TipoLugarTruequeEntity tipo = TipoLugarTruequeEntity.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .activo(dto.getActivo() != null ? dto.getActivo() : true)
                .build();
        return tipoLugarTruequeRepository.save(tipo);
    }

    @Transactional
    public TipoLugarTruequeEntity actualizarTipoLugarTrueque(Long id, CatalogoDTO dto) {
        TipoLugarTruequeEntity tipo = tipoLugarTruequeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo no encontrado"));
        if (dto.getNombre() != null) tipo.setNombre(dto.getNombre());
        if (dto.getDescripcion() != null) tipo.setDescripcion(dto.getDescripcion());
        if (dto.getActivo() != null) tipo.setActivo(dto.getActivo());
        return tipoLugarTruequeRepository.save(tipo);
    }

    @Transactional
    public void eliminarTipoLugarTrueque(Long id) {
        tipoLugarTruequeRepository.deleteById(id);
    }

    // ==================== CATEGORÍAS TURÍSTICAS ====================
    public List<CategoriaTuristicaEntity> findAllCategoriasTuristicas() {
        return categoriaTuristicaRepository.findAllByOrderByNombreAsc();
    }

    public List<CategoriaTuristicaEntity> findCategoriasTuristicasActivas() {
        return categoriaTuristicaRepository.findByActivoTrueOrderByNombreAsc();
    }

    @Transactional
    public CategoriaTuristicaEntity crearCategoriaTuristica(CatalogoDTO dto) {
        CategoriaTuristicaEntity categoria = CategoriaTuristicaEntity.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .activo(dto.getActivo() != null ? dto.getActivo() : true)
                .build();
        return categoriaTuristicaRepository.save(categoria);
    }

    @Transactional
    public CategoriaTuristicaEntity actualizarCategoriaTuristica(Long id, CatalogoDTO dto) {
        CategoriaTuristicaEntity categoria = categoriaTuristicaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría turística no encontrada"));
        if (dto.getNombre() != null) categoria.setNombre(dto.getNombre());
        if (dto.getDescripcion() != null) categoria.setDescripcion(dto.getDescripcion());
        if (dto.getActivo() != null) categoria.setActivo(dto.getActivo());
        return categoriaTuristicaRepository.save(categoria);
    }

    @Transactional
    public void eliminarCategoriaTuristica(Long id) {
        categoriaTuristicaRepository.deleteById(id);
    }
}



