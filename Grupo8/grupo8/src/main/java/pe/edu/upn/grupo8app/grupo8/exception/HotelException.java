package pe.edu.upn.grupo8app.grupo8.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class HotelException extends RuntimeException {
    public HotelException(String message){
        super(message);
    }
}
