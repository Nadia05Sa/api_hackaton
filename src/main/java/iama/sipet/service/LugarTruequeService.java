package iama.sipet.service;

import iama.sipet.dto.LugarTruequeDTO;
import iama.sipet.entity.LugarTruequeEntity;
import iama.sipet.repository.LugarTruequeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class LugarTruequeService {

    @Autowired
    private LugarTruequeRepository lugarTruequeRepository;

    public List<LugarTruequeEntity> findAll() {
        return lugarTruequeRepository.findAllByOrderByNombreAsc();
    }

    public List<LugarTruequeEntity> findActivos() {
        return lugarTruequeRepository.findByActivoTrueOrderByNombreAsc();
    }

    public Optional<LugarTruequeEntity> findById(Long id) {
        return lugarTruequeRepository.findById(id);
    }

    @Transactional
    public LugarTruequeEntity crear(LugarTruequeDTO dto) {
        LugarTruequeEntity lugar = LugarTruequeEntity.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .ubicacion(dto.getUbicacion())
                .direccion(dto.getDireccion())
                .tipo(dto.getTipo())
                .horario(dto.getHorario())
                .telefono(dto.getTelefono())
                .recomendaciones(dto.getRecomendaciones())
                .imagen(dto.getImagen())
                .activo(dto.getActivo() != null ? dto.getActivo() : true)
                .build();

        return lugarTruequeRepository.save(lugar);
    }

    @Transactional
    public LugarTruequeEntity actualizar(Long id, LugarTruequeDTO dto) {
        LugarTruequeEntity lugar = lugarTruequeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lugar de trueque no encontrado"));

        if (dto.getNombre() != null) lugar.setNombre(dto.getNombre());
        if (dto.getDescripcion() != null) lugar.setDescripcion(dto.getDescripcion());
        if (dto.getUbicacion() != null) lugar.setUbicacion(dto.getUbicacion());
        if (dto.getDireccion() != null) lugar.setDireccion(dto.getDireccion());
        if (dto.getTipo() != null) lugar.setTipo(dto.getTipo());
        if (dto.getHorario() != null) lugar.setHorario(dto.getHorario());
        if (dto.getTelefono() != null) lugar.setTelefono(dto.getTelefono());
        if (dto.getRecomendaciones() != null) lugar.setRecomendaciones(dto.getRecomendaciones());
        if (dto.getImagen() != null) lugar.setImagen(dto.getImagen());
        if (dto.getActivo() != null) lugar.setActivo(dto.getActivo());

        return lugarTruequeRepository.save(lugar);
    }

    @Transactional
    public LugarTruequeEntity cambiarEstado(Long id, Boolean activo) {
        LugarTruequeEntity lugar = lugarTruequeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lugar de trueque no encontrado"));
        lugar.setActivo(activo);
        return lugarTruequeRepository.save(lugar);
    }

    @Transactional
    public void eliminar(Long id) {
        if (!lugarTruequeRepository.existsById(id)) {
            throw new RuntimeException("Lugar de trueque no encontrado");
        }
        lugarTruequeRepository.deleteById(id);
    }

    public long countActivos() {
        return lugarTruequeRepository.countByActivo(true);
    }

    public List<Object[]> getLugaresConMasTrueques() {
        return lugarTruequeRepository.findLugaresConMasTrueques();
    }
}



