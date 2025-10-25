package pe.edu.upn.grupo8app.grupo8.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.edu.upn.grupo8app.grupo8.dto.ConsumoRequestDTO;
import pe.edu.upn.grupo8app.grupo8.dto.ReservaRequestDTO;
import pe.edu.upn.grupo8app.grupo8.exception.HotelException;
import pe.edu.upn.grupo8app.grupo8.model.Cliente;
import pe.edu.upn.grupo8app.grupo8.model.Consumo;
import pe.edu.upn.grupo8app.grupo8.model.Empleado;
import pe.edu.upn.grupo8app.grupo8.model.EstadoHabitacion;
import pe.edu.upn.grupo8app.grupo8.model.EstadoReserva;
import pe.edu.upn.grupo8app.grupo8.model.Habitacion;
import pe.edu.upn.grupo8app.grupo8.model.Reserva;
import pe.edu.upn.grupo8app.grupo8.model.Servicio;
import pe.edu.upn.grupo8app.grupo8.respository.ClienteRepository;
import pe.edu.upn.grupo8app.grupo8.respository.ConsumoRepository;
import pe.edu.upn.grupo8app.grupo8.respository.EmpleadoRepository;
import pe.edu.upn.grupo8app.grupo8.respository.EstadoHabitacionRepository;
import pe.edu.upn.grupo8app.grupo8.respository.EstadoReservaRepository;
import pe.edu.upn.grupo8app.grupo8.respository.HabitacionRepository;
import pe.edu.upn.grupo8app.grupo8.respository.PagoRepository;
import pe.edu.upn.grupo8app.grupo8.respository.ReservaRepository;
import pe.edu.upn.grupo8app.grupo8.respository.ServicioRepository;

@Service
public class HotelService {
    @Autowired private ReservaRepository reservaRepository;
    @Autowired private HabitacionRepository habitacionRepository;
    @Autowired private ClienteRepository clienteRepository;
    @Autowired private EmpleadoRepository empleadoRepository;
    @Autowired private EstadoReservaRepository estadoReservaRepository;
    @Autowired private ServicioRepository servicioRepository;
    @Autowired private ConsumoRepository consumoRepository;
    @Autowired private PagoRepository pagoRepository;
    @Autowired private EstadoHabitacionRepository estadoHabitacionRepository;
    @Transactional
    public Reserva registrarReserva(ReservaRequestDTO request) {

        Cliente cliente = clienteRepository.findById(request.getIdCliente())
                .orElseThrow(() -> new HotelException("Cliente con ID " + request.getIdCliente() + " no existe."));
        Empleado empleado = empleadoRepository.findById(request.getIdEmpleado())
                .orElseThrow(() -> new HotelException("Empleado con ID"+request.getIdCliente()+"no existe."));
        Habitacion habitacion = habitacionRepository.findById(request.getIdHabitacion())
                .orElseThrow(() ->new HotelException("Habitacion con ID"+request.getIdHabitacion()+"no existe. "));
        int estadoHab= habitacion.getEstadoHabitacion().getIdEstadoHabitacion();
        if (estadoHab != 1 && estadoHab !=5){
            throw new HotelException("La habitacion no esta disponible. Estado actual: "+ habitacion.getEstadoHabitacion().getDescripcion());    
        }
        EstadoReserva estadoReserva = estadoReservaRepository.findById(request.getIdEstadoReserva()).orElseThrow(()-> new HotelException("Estado de Reserva con ID"+request.getIdEstadoReserva()+"no existe. "));
        BigDecimal precioDia = habitacion.getTipo().getPrecio();
        BigDecimal costoTotal = precioDia.multiply(BigDecimal.valueOf(request.getNumeroDeDias()));
        Reserva nuevaReserva =new Reserva();
        nuevaReserva.setCliente(cliente);
        nuevaReserva.setEmpleado(empleado);
        nuevaReserva.setHabitacion(habitacion);
        nuevaReserva.setEstadoReserva(estadoReserva);
        nuevaReserva.setFechaIngreso(request.getFechaIngreso());
        nuevaReserva.setFechaSalida(request.getFechaIngreso().plusDays(request.getNumeroDeDias()));
        nuevaReserva.setCosto(costoTotal);
        Reserva reservaGuardada= reservaRepository.save(nuevaReserva);
        EstadoHabitacion estadoHabitacion = estadoHabitacionRepository.findById(4).orElseThrow(() -> new HotelException("Estado de Habitacion 'Reservada' (ID 4) no encontrado en la BD."));
        habitacion.setEstadoHabitacion(estadoHabitacion);
        habitacionRepository.save(habitacion);
        return reservaGuardada;
    }
    @Transactional
    public Consumo registrarConsumo(ConsumoRequestDTO request){
        Reserva reserva=reservaRepository.findById(request.getIdReserva()).orElseThrow(() -> new HotelException("Servicio con ID " + request.getIdReserva()+ "no existe. "));
        Servicio servicio = servicioRepository.findById(request.getIdServicio()).orElseThrow(() -> new HotelException("Servicio con ID " + request.getIdServicio() + " no existe."));
        Empleado empleado = empleadoRepository.findById(request.getIdEmpleado()).orElseThrow(() -> new HotelException("Empleado con ID " + request.getIdEmpleado() + " no existe."));
        BigDecimal precioServicio = servicio.getPrecio();
        BigDecimal cantidad = BigDecimal.valueOf(request.getCantidad());
        BigDecimal costoConsumo = precioServicio.multiply(cantidad);
        Consumo nuevoConsumo = new Consumo();
        nuevoConsumo.setReserva(reserva);
        nuevoConsumo.setServicio(servicio);
        nuevoConsumo.setEmpleado(empleado);
        nuevoConsumo.setCantidad(request.getCantidad());
        nuevoConsumo.setPrecio(precioServicio);
        nuevoConsumo.setCosto(costoConsumo);
        nuevoConsumo.setFecha(LocalDateTime.now());
        return consumoRepository.save(nuevoConsumo);
    } 
}
