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
@Table(name = "lugares_turisticos")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LugarTuristicoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    private String ubicacion;

    private String direccion;

    private String categoria;

    private String horario;

    @Column(name = "costo_entrada")
    private String costoEntrada;

    @Column(columnDefinition = "LONGTEXT")
    private String imagen;

    @Column(nullable = false)
    @Default
    private Boolean activo = true;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @OneToMany(mappedBy = "lugarTuristico", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<ResenaEntity> resenas;

    @Transient
    private Double promedioCalificacion;

    @Transient
    private Integer totalResenas;

    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        if (activo == null) activo = true;
    }
}

