package pe.edu.upn.grupo8app.grupo8.model;

import java.math.BigDecimal;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "SERVICIO")
public class Servicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDSERVICIO")
    private Integer idServicio; 

    @Column(name = "DESCRIPCION", nullable = false, length = 100)
    private String descripcion; 

    @Column(name = "PRECIO", nullable = false, precision = 10, scale = 2)
    private BigDecimal precio; 
}