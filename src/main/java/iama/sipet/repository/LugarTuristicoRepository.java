package iama.sipet.repository;

import iama.sipet.entity.LugarTuristicoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LugarTuristicoRepository extends JpaRepository<LugarTuristicoEntity, Long> {
    List<LugarTuristicoEntity> findByActivoTrueOrderByNombreAsc();
    List<LugarTuristicoEntity> findAllByOrderByNombreAsc();
    long countByActivo(Boolean activo);
}



