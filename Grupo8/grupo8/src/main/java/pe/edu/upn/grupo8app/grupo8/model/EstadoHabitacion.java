package pe.edu.upn.grupo8app.grupo8.model; // (reemplaza ## y aaaaa)

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ESTADO_HABITACION")
public class EstadoHabitacion {

    @Id
    @Column(name = "IDESTADOHABITACION", nullable = false)
    private Integer idEstadoHabitacion;

    @Column(name = "DESCRIPCION", nullable = false, length = 20)
    private String descripcion;
    
    // --- AÑADE ESTA COLUMNA ---
    @Column(name = "DETALLE", nullable = false, length = 500)
    private String detalle;
}