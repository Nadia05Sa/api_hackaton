package iama.sipet.dto;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EstadisticasResumenDTO {
    private Long totalTrueques;
    private Long truequesCompletados;
    private Long truequesPendientes;
    private Long totalProductos;
    private Long totalUsuarios;
    private Long totalLugaresTuristicos;
    private Long totalLugaresTrueque;
}



