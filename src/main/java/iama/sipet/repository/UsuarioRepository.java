package iama.sipet.repository;

import iama.sipet.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {
    Optional<UsuarioEntity> findByUsername(String username);
    Optional<UsuarioEntity> findByEmail(String email);
    Optional<UsuarioEntity> findByTokenRecuperacion(String token);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    long countByActivo(Boolean activo);
}



