package iama.sipet.repository;

import iama.sipet.entity.CategoriaTuristicaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoriaTuristicaRepository extends JpaRepository<CategoriaTuristicaEntity, Long> {
    List<CategoriaTuristicaEntity> findByActivoTrueOrderByNombreAsc();
    List<CategoriaTuristicaEntity> findAllByOrderByNombreAsc();
    boolean existsByNombre(String nombre);
}



