package iama.sipet.dto;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PropuestaDTO {
    private Long productoOfrecidoId;
    private Long productoSolicitadoId;
    private String mensaje;
}



