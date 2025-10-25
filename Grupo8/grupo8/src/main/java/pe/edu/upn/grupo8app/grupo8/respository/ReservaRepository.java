package pe.edu.upn.grupo8app.grupo8.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import pe.edu.upn.grupo8app.grupo8.model.Reserva;
@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Integer> {
    
}
