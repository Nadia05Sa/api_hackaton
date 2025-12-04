package iama.sipet.repository;

import iama.sipet.entity.PropuestaTruequeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PropuestaTruequeRepository extends JpaRepository<PropuestaTruequeEntity, Long> {
    
    // Propuestas recibidas: donde el producto solicitado pertenece al usuario
    @Query("SELECT p FROM PropuestaTruequeEntity p WHERE p.productoSolicitado.usuario.id = :userId ORDER BY p.fechaCreacion DESC")
    List<PropuestaTruequeEntity> findPropuestasRecibidas(@Param("userId") Long userId);
    
    // Propuestas enviadas: donde el usuario es el oferente
    List<PropuestaTruequeEntity> findByUsuarioOferenteIdOrderByFechaCreacionDesc(Long userId);
    
    long countByEstado(String estado);
    
    @Query("SELECT FUNCTION('MONTH', p.fechaCreacion), FUNCTION('YEAR', p.fechaCreacion), COUNT(p) " +
           "FROM PropuestaTruequeEntity p " +
           "WHERE p.estado = 'COMPLETADA' " +
           "GROUP BY FUNCTION('YEAR', p.fechaCreacion), FUNCTION('MONTH', p.fechaCreacion) " +
           "ORDER BY FUNCTION('YEAR', p.fechaCreacion) DESC, FUNCTION('MONTH', p.fechaCreacion) DESC")
    List<Object[]> findTruequesPorMes();
    
    List<PropuestaTruequeEntity> findTop10ByEstadoOrderByFechaCreacionDesc(String estado);
    
    List<PropuestaTruequeEntity> findTop10ByOrderByFechaCreacionDesc();
}



