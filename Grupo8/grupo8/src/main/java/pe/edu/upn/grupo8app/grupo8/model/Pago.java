package pe.edu.upn.grupo8app.grupo8.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id; 
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "PAGO")
public class Pago {

    @Id 
    @Column(name = "IDRESERVA")
    private Integer idReserva;


    @OneToOne(fetch = FetchType.LAZY)
    @MapsId 
    @JoinColumn(name = "IDRESERVA")
    private Reserva reserva;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDEMPLEADO", nullable = false) 
    private Empleado empleado;

    @Column(name = "FECHA", nullable = false)
    private LocalDateTime fecha; 

    @Column(name = "IMPORTE", nullable = false, precision = 10, scale = 2)
    private BigDecimal importe; 

    @Column(name = "IMPUESTO", nullable = false, precision = 10, scale = 2)
    private BigDecimal impuesto; 

    @Column(name = "TOTAL", nullable = false, precision = 10, scale = 2)
    private BigDecimal total; 
}
