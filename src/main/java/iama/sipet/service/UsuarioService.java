package iama.sipet.service;

import iama.sipet.dto.RegistroRequest;
import iama.sipet.dto.UsuarioDTO;
import iama.sipet.dto.UsuarioUpdateDTO;
import iama.sipet.entity.UsuarioEntity;
import iama.sipet.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UsuarioService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UsuarioEntity usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));
        
        if (!usuario.getActivo()) {
            throw new UsernameNotFoundException("Usuario desactivado");
        }
        
        List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_" + usuario.getRol()));
        return new org.springframework.security.core.userdetails.User(
                usuario.getUsername(),
                usuario.getPassword(),
                authorities
        );
    }

    public Optional<UsuarioEntity> findByUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }

    public Optional<UsuarioEntity> findById(Long id) {
        return usuarioRepository.findById(id);
    }

    public UsuarioDTO toDTO(UsuarioEntity usuario) {
        return UsuarioDTO.builder()
                .id(usuario.getId())
                .username(usuario.getUsername())
                .nombre(usuario.getNombre())
                .apellidoPaterno(usuario.getApellidoPaterno())
                .apellidoMaterno(usuario.getApellidoMaterno())
                .email(usuario.getEmail())
                .telefono(usuario.getTelefono())
                .foto(usuario.getFoto())
                .rol(usuario.getRol())
                .activo(usuario.getActivo())
                .build();
    }

    @Transactional
    public UsuarioEntity update(Long id, UsuarioUpdateDTO dto) {
        UsuarioEntity usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        if (dto.getNombre() != null) usuario.setNombre(dto.getNombre());
        if (dto.getApellidoPaterno() != null) usuario.setApellidoPaterno(dto.getApellidoPaterno());
        if (dto.getApellidoMaterno() != null) usuario.setApellidoMaterno(dto.getApellidoMaterno());
        if (dto.getEmail() != null) usuario.setEmail(dto.getEmail());
        if (dto.getTelefono() != null) usuario.setTelefono(dto.getTelefono());
        
        return usuarioRepository.save(usuario);
    }

    @Transactional
    public UsuarioEntity updateFoto(Long id, String fotoBase64) {
        UsuarioEntity usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        usuario.setFoto(fotoBase64);
        return usuarioRepository.save(usuario);
    }

    @Transactional
    public String generarTokenRecuperacion(String username) {
        UsuarioEntity usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        String token = UUID.randomUUID().toString();
        usuario.setTokenRecuperacion(token);
        usuario.setFechaToken(LocalDateTime.now());
        usuarioRepository.save(usuario);
        
        return token;
    }

    public boolean validarTokenRecuperacion(String token) {
        Optional<UsuarioEntity> usuario = usuarioRepository.findByTokenRecuperacion(token);
        if (usuario.isEmpty()) return false;
        
        // Token válido por 24 horas
        LocalDateTime fechaToken = usuario.get().getFechaToken();
        return fechaToken != null && fechaToken.plusHours(24).isAfter(LocalDateTime.now());
    }

    @Transactional
    public void cambiarPassword(String username, String newPassword) {
        UsuarioEntity usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        usuario.setPassword(passwordEncoder.encode(newPassword));
        usuario.setTokenRecuperacion(null);
        usuario.setFechaToken(null);
        usuarioRepository.save(usuario);
    }

    public long countUsuarios() {
        return usuarioRepository.countByActivo(true);
    }

    @Transactional
    public UsuarioEntity registrar(RegistroRequest request) {
        // Validar que el username no exista
        if (usuarioRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("El nombre de usuario ya está en uso");
        }

        // Validar que el email no exista (si se proporciona)
        if (request.getEmail() != null && !request.getEmail().isEmpty()) {
            if (usuarioRepository.existsByEmail(request.getEmail())) {
                throw new RuntimeException("El email ya está registrado");
            }
        }

        // Crear el nuevo usuario
        UsuarioEntity usuario = UsuarioEntity.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .nombre(request.getNombre())
                .apellidoPaterno(request.getApellidoPaterno())
                .apellidoMaterno(request.getApellidoMaterno())
                .email(request.getEmail())
                .telefono(request.getTelefono())
                .rol("USUARIO") // Por defecto es usuario normal
                .activo(true)
                .build();

        return usuarioRepository.save(usuario);
    }
}


