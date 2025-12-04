package iama.sipet.repository;

import iama.sipet.entity.EstadoProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EstadoProductoRepository extends JpaRepository<EstadoProductoEntity, Long> {
    List<EstadoProductoEntity> findByActivoTrueOrderByNombreAsc();
    List<EstadoProductoEntity> findAllByOrderByNombreAsc();
    boolean existsByNombre(String nombre);
}



