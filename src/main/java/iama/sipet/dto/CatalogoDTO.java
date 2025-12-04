package iama.sipet.dto;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CatalogoDTO {
    private String nombre;
    private String descripcion;
    private Boolean activo;
}



