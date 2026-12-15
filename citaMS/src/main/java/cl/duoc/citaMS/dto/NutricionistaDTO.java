package cl.duoc.citaMS.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NutricionistaDTO {

    private Integer id;
    private String nombre;
    private String especialidad;
    private String correo;
    private String diasAtencion;
    private String horario;
}
