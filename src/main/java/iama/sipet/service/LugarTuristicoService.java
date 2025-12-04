package iama.sipet.service;

import iama.sipet.dto.LugarTuristicoDTO;
import iama.sipet.entity.LugarTuristicoEntity;
import iama.sipet.repository.LugarTuristicoRepository;
import iama.sipet.repository.ResenaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class LugarTuristicoService {

    @Autowired
    private LugarTuristicoRepository lugarTuristicoRepository;

    @Autowired
    private ResenaRepository resenaRepository;

    public List<LugarTuristicoEntity> findAll() {
        List<LugarTuristicoEntity> lugares = lugarTuristicoRepository.findAllByOrderByNombreAsc();
        lugares.forEach(this::calcularPromedioCalificacion);
        return lugares;
    }

    public List<LugarTuristicoEntity> findActivos() {
        List<LugarTuristicoEntity> lugares = lugarTuristicoRepository.findByActivoTrueOrderByNombreAsc();
        lugares.forEach(this::calcularPromedioCalificacion);
        return lugares;
    }

    public Optional<LugarTuristicoEntity> findById(Long id) {
        Optional<LugarTuristicoEntity> lugar = lugarTuristicoRepository.findById(id);
        lugar.ifPresent(this::calcularPromedioCalificacion);
        return lugar;
    }

    private void calcularPromedioCalificacion(LugarTuristicoEntity lugar) {
        Double promedio = resenaRepository.findPromedioCalificacionByLugarId(lugar.getId());
        lugar.setPromedioCalificacion(promedio != null ? promedio : 0.0);
        lugar.setTotalResenas((int) resenaRepository.countByLugarTuristicoId(lugar.getId()));
    }

    @Transactional
    public LugarTuristicoEntity crear(LugarTuristicoDTO dto) {
        LugarTuristicoEntity lugar = LugarTuristicoEntity.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .ubicacion(dto.getUbicacion())
                .direccion(dto.getDireccion())
                .categoria(dto.getCategoria())
                .horario(dto.getHorario())
                .costoEntrada(dto.getCostoEntrada())
                .imagen(dto.getImagen())
                .activo(dto.getActivo() != null ? dto.getActivo() : true)
                .build();

        return lugarTuristicoRepository.save(lugar);
    }

    @Transactional
    public LugarTuristicoEntity actualizar(Long id, LugarTuristicoDTO dto) {
        LugarTuristicoEntity lugar = lugarTuristicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lugar turístico no encontrado"));

        if (dto.getNombre() != null) lugar.setNombre(dto.getNombre());
        if (dto.getDescripcion() != null) lugar.setDescripcion(dto.getDescripcion());
        if (dto.getUbicacion() != null) lugar.setUbicacion(dto.getUbicacion());
        if (dto.getDireccion() != null) lugar.setDireccion(dto.getDireccion());
        if (dto.getCategoria() != null) lugar.setCategoria(dto.getCategoria());
        if (dto.getHorario() != null) lugar.setHorario(dto.getHorario());
        if (dto.getCostoEntrada() != null) lugar.setCostoEntrada(dto.getCostoEntrada());
        if (dto.getImagen() != null) lugar.setImagen(dto.getImagen());
        if (dto.getActivo() != null) lugar.setActivo(dto.getActivo());

        return lugarTuristicoRepository.save(lugar);
    }

    @Transactional
    public LugarTuristicoEntity cambiarEstado(Long id, Boolean activo) {
        LugarTuristicoEntity lugar = lugarTuristicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lugar turístico no encontrado"));
        lugar.setActivo(activo);
        return lugarTuristicoRepository.save(lugar);
    }

    @Transactional
    public void eliminar(Long id) {
        if (!lugarTuristicoRepository.existsById(id)) {
            throw new RuntimeException("Lugar turístico no encontrado");
        }
        lugarTuristicoRepository.deleteById(id);
    }

    public long countActivos() {
        return lugarTuristicoRepository.countByActivo(true);
    }
}



