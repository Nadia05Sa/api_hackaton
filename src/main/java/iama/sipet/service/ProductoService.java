package iama.sipet.service;

import iama.sipet.dto.ProductoDTO;
import iama.sipet.entity.LugarTruequeEntity;
import iama.sipet.entity.ProductoEntity;
import iama.sipet.entity.UsuarioEntity;
import iama.sipet.repository.LugarTruequeRepository;
import iama.sipet.repository.ProductoRepository;
import iama.sipet.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private LugarTruequeRepository lugarTruequeRepository;

    public List<ProductoEntity> findAllDisponibles() {
        return productoRepository.findByActivoTrueAndDisponibleTrueOrderByFechaCreacionDesc();
    }

    public Optional<ProductoEntity> findById(Long id) {
        return productoRepository.findById(id);
    }

    public List<ProductoEntity> findByUsuarioId(Long userId) {
        return productoRepository.findByUsuarioIdOrderByFechaCreacionDesc(userId);
    }

    public List<ProductoEntity> findMisProductos(String username) {
        UsuarioEntity usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return productoRepository.findByUsuarioOrderByFechaCreacionDesc(usuario);
    }

    @Transactional
    public ProductoEntity crear(ProductoDTO dto, String username) {
        UsuarioEntity usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        ProductoEntity producto = ProductoEntity.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .categorias(dto.getCategorias() != null ? String.join(",", dto.getCategorias()) : null)
                .estado(dto.getEstado())
                .intercambioPor(dto.getIntercambioPor())
                .ubicacion(dto.getUbicacion())
                .imagenes(dto.getImagenes() != null ? String.join("|||", dto.getImagenes()) : null)
                .usuario(usuario)
                .activo(true)
                .disponible(true)
                .build();

        if (dto.getLugarTruequeId() != null) {
            LugarTruequeEntity lugar = lugarTruequeRepository.findById(dto.getLugarTruequeId())
                    .orElse(null);
            producto.setLugarTrueque(lugar);
        }

        return productoRepository.save(producto);
    }

    @Transactional
    public ProductoEntity actualizar(Long id, ProductoDTO dto, String username) {
        ProductoEntity producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        // Verificar que el producto pertenece al usuario
        if (!producto.getUsuario().getUsername().equals(username)) {
            throw new RuntimeException("No tienes permiso para editar este producto");
        }

        if (dto.getNombre() != null) producto.setNombre(dto.getNombre());
        if (dto.getDescripcion() != null) producto.setDescripcion(dto.getDescripcion());
        if (dto.getCategorias() != null) producto.setCategorias(String.join(",", dto.getCategorias()));
        if (dto.getEstado() != null) producto.setEstado(dto.getEstado());
        if (dto.getIntercambioPor() != null) producto.setIntercambioPor(dto.getIntercambioPor());
        if (dto.getUbicacion() != null) producto.setUbicacion(dto.getUbicacion());
        if (dto.getImagenes() != null) producto.setImagenes(String.join("|||", dto.getImagenes()));
        
        if (dto.getLugarTruequeId() != null) {
            LugarTruequeEntity lugar = lugarTruequeRepository.findById(dto.getLugarTruequeId()).orElse(null);
            producto.setLugarTrueque(lugar);
        }

        return productoRepository.save(producto);
    }

    @Transactional
    public void eliminar(Long id, String username) {
        ProductoEntity producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        if (!producto.getUsuario().getUsername().equals(username)) {
            throw new RuntimeException("No tienes permiso para eliminar este producto");
        }

        productoRepository.delete(producto);
    }

    @Transactional
    public ProductoEntity cambiarEstado(Long id, Boolean activo, String username) {
        ProductoEntity producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        if (!producto.getUsuario().getUsername().equals(username)) {
            throw new RuntimeException("No tienes permiso para cambiar el estado de este producto");
        }

        producto.setActivo(activo);
        return productoRepository.save(producto);
    }

    public long countProductos() {
        return productoRepository.countByActivo(true);
    }

    public List<Object[]> getCategoriasPopulares() {
        return productoRepository.findCategoriasPopulares();
    }
}



