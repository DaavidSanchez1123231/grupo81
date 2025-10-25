package pe.edu.upn.grupo8app.grupo8.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import pe.edu.upn.grupo8app.grupo8.dto.ErrorResponseDTO;

@ControllerAdvice 
public class GlobalExceptionHandler {

    
    @ExceptionHandler(HotelException.class)
    public ResponseEntity<ErrorResponseDTO> handleHotelException(HotelException ex, WebRequest request) {
        
        
        ErrorResponseDTO errorDto = new ErrorResponseDTO(ex.getMessage());
        
        
        return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
    }
    
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleGlobalException(Exception ex, WebRequest request) {
        
        
        ErrorResponseDTO errorDto = new ErrorResponseDTO("Error interno en el servidor. Contacte al administrador.");
        ex.printStackTrace(); 
        
        return new ResponseEntity<>(errorDto, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}