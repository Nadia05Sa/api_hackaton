package iama.sipet.repository;

import iama.sipet.entity.ResenaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResenaRepository extends JpaRepository<ResenaEntity, Long> {
    List<ResenaEntity> findByLugarTuristicoIdOrderByFechaCreacionDesc(Long lugarTuristicoId);
    
    @Query("SELECT AVG(r.calificacion) FROM ResenaEntity r WHERE r.lugarTuristico.id = :lugarId")
    Double findPromedioCalificacionByLugarId(@Param("lugarId") Long lugarId);
    
    long countByLugarTuristicoId(Long lugarTuristicoId);
    
    boolean existsByLugarTuristicoIdAndUsuarioId(Long lugarTuristicoId, Long usuarioId);
}



