package iama.sipet.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Builder.Default;

@Entity
@Table(name = "categorias_turisticas")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CategoriaTuristicaEntity {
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

