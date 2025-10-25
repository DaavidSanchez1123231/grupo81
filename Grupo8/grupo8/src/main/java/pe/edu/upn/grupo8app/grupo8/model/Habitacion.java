package pe.edu.upn.grupo8app.grupo8.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "HABITACION")
public class Habitacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDHABITACION")
    private Integer idHabitacion;

    @Column(name = "CODIGO", nullable = false, length = 20)
    private String codigo;

    @Column(name = "PISO", nullable = false)
    private Integer piso; 

    // Relación con TIPO
    @ManyToOne(fetch = FetchType.LAZY) // 'Muchos-a-Uno'
    @JoinColumn(name = "IDTIPO", nullable = false) // Columna FK en esta tabla [cite: 44]
    private Tipo tipo;

    // Relación con ESTADO_HABITACION
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDESTADOHABITACION", nullable = false) // Columna FK [cite: 44]
    private EstadoHabitacion estadoHabitacion;
}
