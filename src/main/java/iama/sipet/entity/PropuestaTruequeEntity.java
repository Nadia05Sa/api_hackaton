package iama.sipet.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Builder.Default;

import java.time.LocalDateTime;

@Entity
@Table(name = "propuestas_trueque")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PropuestaTruequeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "producto_ofrecido_id", nullable = false)
    private ProductoEntity productoOfrecido;

    @ManyToOne
    @JoinColumn(name = "producto_solicitado_id", nullable = false)
    private ProductoEntity productoSolicitado;

    @ManyToOne
    @JoinColumn(name = "usuario_oferente_id", nullable = false)
    private UsuarioEntity usuarioOferente;

    @Column(columnDefinition = "TEXT")
    private String mensaje;

    // PENDIENTE, ACEPTADA, RECHAZADA, CANCELADA, COMPLETADA
    @Column(nullable = false)
    @Default
    private String estado = "PENDIENTE";

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_respuesta")
    private LocalDateTime fechaRespuesta;

    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        if (estado == null) estado = "PENDIENTE";
    }
}

