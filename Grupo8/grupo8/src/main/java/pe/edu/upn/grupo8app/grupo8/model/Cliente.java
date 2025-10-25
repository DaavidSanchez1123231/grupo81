package pe.edu.upn.grupo8app.grupo8.model; 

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
@Table(name = "CLIENTE") 
public class Cliente {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Indica que es autoincremental (IDENTITY) [cite: 54]
    @Column(name = "IDCLIENTE") // Mapea este atributo a la columna "IDCLIENTE" [cite: 54]
    private Integer idCliente;

    @Column(name = "APELLIDO", nullable = false, length = 100) // Columna "APELLIDO", no nula, max 100 chars [cite: 55]
    private String apellido;

    @Column(name = "NOMBRE", nullable = false, length = 100) // Columna "NOMBRE" [cite: 55]
    private String nombre;

    @Column(name = "EMAIL", nullable = false, length = 100) // Columna "EMAIL" [cite: 55]
    private String email;

    @Column(name = "TELEFONO", nullable = false, length = 15) // Columna "TELEFONO" [cite: 55]
    private String telefono;
}