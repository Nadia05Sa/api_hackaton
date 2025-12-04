package iama.sipet.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Builder.Default;

@Entity
@Table(name = "estados_producto")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EstadoProductoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nombre;

    private String descripcion;

    @Column(nullable = false)
    @Default
    private Boolean activo = true;
}

