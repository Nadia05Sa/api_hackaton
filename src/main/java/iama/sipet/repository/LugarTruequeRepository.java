package iama.sipet.repository;

import iama.sipet.entity.LugarTruequeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LugarTruequeRepository extends JpaRepository<LugarTruequeEntity, Long> {
    List<LugarTruequeEntity> findByActivoTrueOrderByNombreAsc();
    List<LugarTruequeEntity> findAllByOrderByNombreAsc();
    long countByActivo(Boolean activo);
    
    @Query("SELECT lt.nombre, COUNT(p) FROM LugarTruequeEntity lt " +
           "LEFT JOIN ProductoEntity p ON p.lugarTrueque.id = lt.id " +
           "WHERE lt.activo = true " +
           "GROUP BY lt.id, lt.nombre " +
           "ORDER BY COUNT(p) DESC")
    List<Object[]> findLugaresConMasTrueques();
}



