package pe.edu.upn.grupo8app.grupo8.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ReservaRequestDTO {
    private Integer idEmpleado;
    private Integer idHabitacion;
    private Integer idCliente;
    private Integer idEstadoReserva;
    private LocalDateTime fechaIngreso;
    private long numeroDeDias;   
}
