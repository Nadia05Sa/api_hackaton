package iama.sipet.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Builder.Default;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "productos")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    // Almacena las categorías como JSON o separadas por coma
    @Column(columnDefinition = "TEXT")
    private String categorias;

    private String estado;

    @Column(name = "intercambio_por", columnDefinition = "TEXT")
    private String intercambioPor;

    private String ubicacion;

    @ManyToOne
    @JoinColumn(name = "lugar_trueque_id")
    private LugarTruequeEntity lugarTrueque;

    // Almacena las imágenes en base64 separadas por delimitador
    @Column(columnDefinition = "LONGTEXT")
    private String imagenes;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private UsuarioEntity usuario;

    @Column(nullable = false)
    @Default
    private Boolean activo = true;

    @Column(nullable = false)
    @Default
    private Boolean disponible = true;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    @OneToMany(mappedBy = "productoOfrecido", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<PropuestaTruequeEntity> propuestasComoOfrecido;

    @OneToMany(mappedBy = "productoSolicitado", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<PropuestaTruequeEntity> propuestasComoSolicitado;

    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        fechaActualizacion = LocalDateTime.now();
        if (activo == null) activo = true;
        if (disponible == null) disponible = true;
    }

    @PreUpdate
    protected void onUpdate() {
        fechaActualizacion = LocalDateTime.now();
    }
}

