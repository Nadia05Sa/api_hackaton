package iama.sipet.service;

import iama.sipet.dto.PropuestaDTO;
import iama.sipet.entity.ProductoEntity;
import iama.sipet.entity.PropuestaTruequeEntity;
import iama.sipet.entity.UsuarioEntity;
import iama.sipet.repository.ProductoRepository;
import iama.sipet.repository.PropuestaTruequeRepository;
import iama.sipet.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PropuestaTruequeService {

    @Autowired
    private PropuestaTruequeRepository propuestaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<PropuestaTruequeEntity> getPropuestasRecibidas(String username) {
        UsuarioEntity usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return propuestaRepository.findPropuestasRecibidas(usuario.getId());
    }

    public List<PropuestaTruequeEntity> getPropuestasEnviadas(String username) {
        UsuarioEntity usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return propuestaRepository.findByUsuarioOferenteIdOrderByFechaCreacionDesc(usuario.getId());
    }

    @Transactional
    public PropuestaTruequeEntity crear(PropuestaDTO dto, String username) {
        UsuarioEntity usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        ProductoEntity productoOfrecido = productoRepository.findById(dto.getProductoOfrecidoId())
                .orElseThrow(() -> new RuntimeException("Producto ofrecido no encontrado"));

        ProductoEntity productoSolicitado = productoRepository.findById(dto.getProductoSolicitadoId())
                .orElseThrow(() -> new RuntimeException("Producto solicitado no encontrado"));

        // Verificar que el producto ofrecido pertenece al usuario
        if (!productoOfrecido.getUsuario().getUsername().equals(username)) {
            throw new RuntimeException("El producto ofrecido no te pertenece");
        }

        // Verificar que el producto solicitado no pertenece al usuario
        if (productoSolicitado.getUsuario().getUsername().equals(username)) {
            throw new RuntimeException("No puedes solicitar tu propio producto");
        }

        // Verificar que ambos productos están disponibles
        if (!productoOfrecido.getDisponible() || !productoSolicitado.getDisponible()) {
            throw new RuntimeException("Uno de los productos no está disponible");
        }

        PropuestaTruequeEntity propuesta = PropuestaTruequeEntity.builder()
                .productoOfrecido(productoOfrecido)
                .productoSolicitado(productoSolicitado)
                .usuarioOferente(usuario)
                .mensaje(dto.getMensaje())
                .estado("PENDIENTE")
                .build();

        return propuestaRepository.save(propuesta);
    }

    @Transactional
    public PropuestaTruequeEntity aceptar(Long id, String username) {
        PropuestaTruequeEntity propuesta = propuestaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Propuesta no encontrada"));

        // Verificar que el usuario es el dueño del producto solicitado
        if (!propuesta.getProductoSolicitado().getUsuario().getUsername().equals(username)) {
            throw new RuntimeException("No tienes permiso para aceptar esta propuesta");
        }

        if (!propuesta.getEstado().equals("PENDIENTE")) {
            throw new RuntimeException("La propuesta ya fue procesada");
        }

        propuesta.setEstado("ACEPTADA");
        propuesta.setFechaRespuesta(LocalDateTime.now());

        // Marcar productos como no disponibles
        propuesta.getProductoOfrecido().setDisponible(false);
        propuesta.getProductoSolicitado().setDisponible(false);
        productoRepository.save(propuesta.getProductoOfrecido());
        productoRepository.save(propuesta.getProductoSolicitado());

        return propuestaRepository.save(propuesta);
    }

    @Transactional
    public PropuestaTruequeEntity rechazar(Long id, String username) {
        PropuestaTruequeEntity propuesta = propuestaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Propuesta no encontrada"));

        if (!propuesta.getProductoSolicitado().getUsuario().getUsername().equals(username)) {
            throw new RuntimeException("No tienes permiso para rechazar esta propuesta");
        }

        if (!propuesta.getEstado().equals("PENDIENTE")) {
            throw new RuntimeException("La propuesta ya fue procesada");
        }

        propuesta.setEstado("RECHAZADA");
        propuesta.setFechaRespuesta(LocalDateTime.now());

        return propuestaRepository.save(propuesta);
    }

    @Transactional
    public void cancelar(Long id, String username) {
        PropuestaTruequeEntity propuesta = propuestaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Propuesta no encontrada"));

        if (!propuesta.getUsuarioOferente().getUsername().equals(username)) {
            throw new RuntimeException("No tienes permiso para cancelar esta propuesta");
        }

        if (!propuesta.getEstado().equals("PENDIENTE")) {
            throw new RuntimeException("Solo puedes cancelar propuestas pendientes");
        }

        propuestaRepository.delete(propuesta);
    }

    public long countTotal() {
        return propuestaRepository.count();
    }

    public long countByEstado(String estado) {
        return propuestaRepository.countByEstado(estado);
    }

    public List<Object[]> getTruequesPorMes() {
        return propuestaRepository.findTruequesPorMes();
    }

    public List<PropuestaTruequeEntity> getUltimosTrueques() {
        return propuestaRepository.findTop10ByOrderByFechaCreacionDesc();
    }
}

