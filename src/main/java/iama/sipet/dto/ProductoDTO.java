package iama.sipet.dto;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductoDTO {
    private String nombre;
    private String descripcion;
    private List<String> categorias;
    private String estado;
    private String intercambioPor;
    private String ubicacion;
    private Long lugarTruequeId;
    private List<String> imagenes;
}



