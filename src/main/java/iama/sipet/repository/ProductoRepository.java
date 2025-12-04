package iama.sipet.repository;

import iama.sipet.entity.ProductoEntity;
import iama.sipet.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<ProductoEntity, Long> {
    List<ProductoEntity> findByActivoTrueAndDisponibleTrueOrderByFechaCreacionDesc();
    List<ProductoEntity> findByUsuarioOrderByFechaCreacionDesc(UsuarioEntity usuario);
    List<ProductoEntity> findByUsuarioIdOrderByFechaCreacionDesc(Long userId);
    long countByActivo(Boolean activo);
    
    @Query("SELECT p.categorias, COUNT(p) FROM ProductoEntity p WHERE p.activo = true GROUP BY p.categorias ORDER BY COUNT(p) DESC")
    List<Object[]> findCategoriasPopulares();
}



