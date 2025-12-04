package iama.sipet.dto;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LugarTruequeDTO {
    private String nombre;
    private String descripcion;
    private String ubicacion;
    private String direccion;
    private String tipo;
    private String horario;
    private String telefono;
    private String recomendaciones;
    private String imagen;
    private Boolean activo;
}



