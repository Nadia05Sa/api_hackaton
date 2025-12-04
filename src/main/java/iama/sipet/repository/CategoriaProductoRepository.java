package iama.sipet.repository;

import iama.sipet.entity.CategoriaProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoriaProductoRepository extends JpaRepository<CategoriaProductoEntity, Long> {
    List<CategoriaProductoEntity> findByActivoTrueOrderByNombreAsc();
    List<CategoriaProductoEntity> findAllByOrderByNombreAsc();
    boolean existsByNombre(String nombre);
}



