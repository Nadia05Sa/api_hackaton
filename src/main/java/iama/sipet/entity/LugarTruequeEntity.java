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
@Table(name = "lugares_trueque")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LugarTruequeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    private String ubicacion;

    private String direccion;

    private String tipo;

    private String horario;

    private String telefono;

    @Column(columnDefinition = "TEXT")
    private String recomendaciones;

    @Column(columnDefinition = "LONGTEXT")
    private String imagen;

    @Column(nullable = false)
    @Default
    private Boolean activo = true;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @OneToMany(mappedBy = "lugarTrueque")
    @JsonIgnore
    private List<ProductoEntity> productos;

    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        if (activo == null) activo = true;
    }
}

