package iama.sipet.dto;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LugarTuristicoDTO {
    private String nombre;
    private String descripcion;
    private String ubicacion;
    private String direccion;
    private String categoria;
    private String horario;
    private String costoEntrada;
    private String imagen;
    private Boolean activo;
}



