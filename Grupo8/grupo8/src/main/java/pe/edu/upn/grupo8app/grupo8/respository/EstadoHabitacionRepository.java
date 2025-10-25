package pe.edu.upn.grupo8app.grupo8.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import pe.edu.upn.grupo8app.grupo8.model.EstadoHabitacion;

@Repository
public interface EstadoHabitacionRepository extends JpaRepository<EstadoHabitacion, Integer> {
    
}
