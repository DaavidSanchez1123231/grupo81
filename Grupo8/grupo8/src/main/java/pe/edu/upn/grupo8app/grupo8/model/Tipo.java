package pe.edu.upn.grupo8app.grupo8.model; // (reemplaza ## y aaaaa)

import java.math.BigDecimal;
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
@Table(name = "TIPO")
public class Tipo {

    @Id // No es autoincremental, es un 'int' simple [cite: 31]
    @Column(name = "IDTIPO", nullable = false)
    private Integer idTipo;

    @Column(name = "DESCRIPCION", nullable = false, length = 20)
    private String descripcion;

    @Column(name = "PRECIO", nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;
}