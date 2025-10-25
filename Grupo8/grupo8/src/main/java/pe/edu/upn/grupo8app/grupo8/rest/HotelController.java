package pe.edu.upn.grupo8app.grupo8.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.edu.upn.grupo8app.grupo8.dto.ConsumoRequestDTO;
import pe.edu.upn.grupo8app.grupo8.dto.ReservaRequestDTO;
import pe.edu.upn.grupo8app.grupo8.model.Consumo;
import pe.edu.upn.grupo8app.grupo8.model.Reserva;
import pe.edu.upn.grupo8app.grupo8.service.HotelService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/v1/hotel")
public class HotelController {
    @Autowired
    private HotelService hotelService;
    @PostMapping("/reservas")
    public ResponseEntity<Reserva> registrarReserva(@RequestBody ReservaRequestDTO request) {
        
        Reserva reservaCreada = hotelService.registrarReserva(request);
       
        return new ResponseEntity<>(reservaCreada, HttpStatus.CREATED); 
    }
    @PostMapping("/consumos")
    public ResponseEntity<Consumo> registrarConsumo(@RequestBody ConsumoRequestDTO request) {
        Consumo consumoCreado = hotelService.registrarConsumo(request);
       
        return new ResponseEntity<>(consumoCreado, HttpStatus.CREATED);
    }
    

    
}
