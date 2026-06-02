package bo.cafeandino.exception;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import java.util.*;

@RestControllerAdvice   // Intercepta errores de TODOS los controllers
public class GlobalExceptionHandler {

    // Cuando un recurso no existe → 404
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(
            RuntimeException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", ex.getMessage()));
    }

    // Cuando @Valid falla → 400 con detalle de cada campo
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(
            MethodArgumentNotValidException ex) {
        Map<String, String> errores = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(fe ->
            errores.put(fe.getField(), fe.getDefaultMessage()));
        return ResponseEntity
                .badRequest()
                .body(Map.of(
                    "status", 400,
                    "errores", errores));
    }
}