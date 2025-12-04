package iama.sipet.config;

import iama.sipet.entity.*;
import iama.sipet.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AlmaViajeraDataInitializer implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CategoriaProductoRepository categoriaProductoRepository;

    @Autowired
    private EstadoProductoRepository estadoProductoRepository;

    @Autowired
    private TipoLugarTruequeRepository tipoLugarTruequeRepository;

    @Autowired
    private CategoriaTuristicaRepository categoriaTuristicaRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Crear usuario admin por defecto si no existe
        if (!usuarioRepository.existsByUsername("admin")) {
            UsuarioEntity admin = UsuarioEntity.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("admin123"))
                    .nombre("Administrador")
                    .apellidoPaterno("Sistema")
                    .apellidoMaterno("")
                    .email("admin@almaviajera.com")
                    .rol("ADMIN")
                    .activo(true)
                    .build();
            usuarioRepository.save(admin);
            System.out.println("✅ Usuario admin creado exitosamente");
        }

        // Crear usuario de prueba si no existe
        if (!usuarioRepository.existsByUsername("usuario")) {
            UsuarioEntity usuario = UsuarioEntity.builder()
                    .username("usuario")
                    .password(passwordEncoder.encode("usuario123"))
                    .nombre("Usuario")
                    .apellidoPaterno("De Prueba")
                    .apellidoMaterno("")
                    .email("usuario@almaviajera.com")
                    .rol("USUARIO")
                    .activo(true)
                    .build();
            usuarioRepository.save(usuario);
            System.out.println("✅ Usuario de prueba creado exitosamente");
        }

        // Inicializar categorías de productos
        if (categoriaProductoRepository.count() == 0) {
            String[] categorias = {"Artesanías", "Ropa", "Electrónica", "Libros", "Juguetes", 
                                   "Hogar", "Deportes", "Arte", "Música", "Otros"};
            for (String cat : categorias) {
                categoriaProductoRepository.save(CategoriaProductoEntity.builder()
                        .nombre(cat)
                        .descripcion("Categoría de " + cat.toLowerCase())
                        .activo(true)
                        .build());
            }
            System.out.println("✅ Categorías de productos creadas");
        }

        // Inicializar estados de productos
        if (estadoProductoRepository.count() == 0) {
            String[] estados = {"Nuevo", "Como nuevo", "Buen estado", "Usado", "Para reparar"};
            for (String estado : estados) {
                estadoProductoRepository.save(EstadoProductoEntity.builder()
                        .nombre(estado)
                        .descripcion("Estado: " + estado)
                        .activo(true)
                        .build());
            }
            System.out.println("✅ Estados de productos creados");
        }

        // Inicializar tipos de lugar de trueque
        if (tipoLugarTruequeRepository.count() == 0) {
            String[] tipos = {"Tianguis", "Mercado", "Plaza", "Feria", "Centro comunitario"};
            for (String tipo : tipos) {
                tipoLugarTruequeRepository.save(TipoLugarTruequeEntity.builder()
                        .nombre(tipo)
                        .descripcion("Tipo de lugar: " + tipo)
                        .activo(true)
                        .build());
            }
            System.out.println("✅ Tipos de lugar de trueque creados");
        }

        // Inicializar categorías turísticas
        if (categoriaTuristicaRepository.count() == 0) {
            String[] categoriasTuristicas = {"Arqueológico", "Natural", "Gastronómico", 
                                              "Cultural", "Religioso", "Aventura", "Playas"};
            for (String cat : categoriasTuristicas) {
                categoriaTuristicaRepository.save(CategoriaTuristicaEntity.builder()
                        .nombre(cat)
                        .descripcion("Categoría turística: " + cat)
                        .activo(true)
                        .build());
            }
            System.out.println("✅ Categorías turísticas creadas");
        }

        System.out.println("🚀 Alma Viajera API inicializada correctamente");
    }
}



