package pe.edu.upn.grupo8app.grupo8.dto;

import lombok.Data;

@Data
public class ConsumoRequestDTO {
    private Integer idEmpleado;
    private Integer idReserva;
    private Integer idServicio;
    private Integer cantidad;   
}
