package iama.sipet.service;

import iama.sipet.dto.ResenaDTO;
import iama.sipet.entity.LugarTuristicoEntity;
import iama.sipet.entity.ResenaEntity;
import iama.sipet.entity.UsuarioEntity;
import iama.sipet.repository.LugarTuristicoRepository;
import iama.sipet.repository.ResenaRepository;
import iama.sipet.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ResenaService {

    @Autowired
    private ResenaRepository resenaRepository;

    @Autowired
    private LugarTuristicoRepository lugarTuristicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<ResenaEntity> findByLugarTuristicoId(Long lugarId) {
        return resenaRepository.findByLugarTuristicoIdOrderByFechaCreacionDesc(lugarId);
    }

    @Transactional
    public ResenaEntity crear(Long lugarId, ResenaDTO dto, String username) {
        UsuarioEntity usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        LugarTuristicoEntity lugar = lugarTuristicoRepository.findById(lugarId)
                .orElseThrow(() -> new RuntimeException("Lugar turístico no encontrado"));

        // Verificar que el usuario no haya hecho ya una reseña
        if (resenaRepository.existsByLugarTuristicoIdAndUsuarioId(lugarId, usuario.getId())) {
            throw new RuntimeException("Ya has dejado una reseña para este lugar");
        }

        // Validar calificación
        if (dto.getCalificacion() < 1 || dto.getCalificacion() > 5) {
            throw new RuntimeException("La calificación debe estar entre 1 y 5");
        }

        ResenaEntity resena = ResenaEntity.builder()
                .lugarTuristico(lugar)
                .usuario(usuario)
                .calificacion(dto.getCalificacion())
                .comentario(dto.getComentario())
                .build();

        return resenaRepository.save(resena);
    }

    @Transactional
    public void eliminar(Long id, String username, boolean isAdmin) {
        ResenaEntity resena = resenaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reseña no encontrada"));

        // Solo el autor o admin puede eliminar
        if (!isAdmin && !resena.getUsuario().getUsername().equals(username)) {
            throw new RuntimeException("No tienes permiso para eliminar esta reseña");
        }

        resenaRepository.delete(resena);
    }
}



