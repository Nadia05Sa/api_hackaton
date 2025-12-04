package iama.sipet.repository;

import iama.sipet.entity.TipoLugarTruequeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TipoLugarTruequeRepository extends JpaRepository<TipoLugarTruequeEntity, Long> {
    List<TipoLugarTruequeEntity> findByActivoTrueOrderByNombreAsc();
    List<TipoLugarTruequeEntity> findAllByOrderByNombreAsc();
    boolean existsByNombre(String nombre);
}



