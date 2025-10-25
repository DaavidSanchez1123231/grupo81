package pe.edu.upn.grupo8app.grupo8.model;
import java.math.BigDecimal;
import java.time.LocalDateTime;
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
@Table(name = "CONSUMO")
public class Consumo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDCONSUMO")
    private Integer idConsumo; 

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDEMPLEADO", nullable = false) 
    private Empleado empleado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDRESERVA", nullable = false) 
    private Reserva reserva;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDSERVICIO", nullable = false) 
    private Servicio servicio;

    @Column(name = "FECHA", nullable = false)
    private LocalDateTime fecha; 

    @Column(name = "CANTIDAD", nullable = false)
    private Integer cantidad; 

    @Column(name = "PRECIO", nullable = false, precision = 10, scale = 2)
    private BigDecimal precio; 

    @Column(name = "COSTO", nullable = false, precision = 10, scale = 2)
    private BigDecimal costo;
}