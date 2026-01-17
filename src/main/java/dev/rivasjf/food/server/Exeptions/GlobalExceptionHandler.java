package dev.rivasjf.food.server.Exeptions;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import dev.rivasjf.food.server.Exeptions.dto.ApiError;
import dev.rivasjf.food.server.Exeptions.dto.ApiResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponseDto<Void>> handleValidation(MethodArgumentNotValidException ex) {

        Map<String,String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(),
                        error.getDefaultMessage())
        );

        ApiResponseDto<Void> errorResponses = ApiResponseDto.<Void>builder()
                .success(false)
                .error(ApiError.builder()
                        .code(HttpStatus.BAD_REQUEST.name())
                        .message("Peticion Invalida")
                        .details(errors)
                        .build())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.badRequest().body(errorResponses);
    }

    // Manage NotFoundException
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiResponseDto<Void>> handleNotFoundException(NotFoundException ex) {

        ApiResponseDto<Void> errorResponse = ApiResponseDto.<Void>builder()
                .success(false)
                .error(ApiError.builder()
                        .code(HttpStatus.NOT_FOUND.name())
                        .message(ex.getMessage())
                        .build())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    // Manage ConflictException
    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ApiResponseDto<Void>> handleConflictException(ConflictException ex) {

        ApiResponseDto<Void> errorResponse = ApiResponseDto.<Void>builder()
                .success(false)
                .error(ApiError.builder()
                        .code(HttpStatus.CONFLICT.name())
                        .message(ex.getMessage())
                        .build())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

    // Manage NoResourceFoundException
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ApiResponseDto<Void>> handleNoResourceFoundException(NoResourceFoundException ex) {
        ApiResponseDto<Void> errorResponse = ApiResponseDto.<Void>builder()
                .success(false)
                .error(ApiError.builder()
                        .code(HttpStatus.NOT_FOUND.name())
                        .message("The requested resource was not found.")
                        .build())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    // Manage Path error
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiResponseDto<Void>> handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException ex) {
        String errorDetails = String.format("The parameter '%s' of value '%s' could not be converted to type '%s'",
                ex.getName(), ex.getValue(), ex.getRequiredType().getSimpleName());

        ApiResponseDto<Void> errorResponse = ApiResponseDto.<Void>builder()
                .success(false)
                .error(ApiError.builder()
                        .code(HttpStatus.BAD_REQUEST.name())
                        .message("Invalid parameter type")
                        .details(errorDetails)
                        .build())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }


    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponseDto<Void>> handleUnknowField(HttpMessageNotReadableException ex) {
        Object details = null;

        // Obtenemos la causa raíz de la excepción
        Throwable cause = ex.getCause();

        if (cause instanceof InvalidFormatException inv) {
            details = formatInvalidFormatMessage(inv);
        } else if (cause instanceof com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException unr) {
            details = "Campo desconocido: " + unr.getPropertyName();
        } else {
            // Si no es ninguna de las anteriores, intentamos ver si el mensaje tiene info útil
            details = "Error de formato en el JSON o tipos de datos incompatibles.";
        }

        ApiResponseDto<Void> errorResponse = ApiResponseDto.<Void>builder()
                .success(false)
                .error(ApiError.builder()
                        .code(HttpStatus.BAD_REQUEST.name())
                        .message("Invalid request body")
                        .details(details)
                        .build())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.badRequest().body(errorResponse);
    }

    // Método auxiliar para limpiar el código principal
    private String formatInvalidFormatMessage(InvalidFormatException cause) {
        String fieldPath = cause.getPath().stream()
                .map(ref -> ref.getFieldName() != null ? ref.getFieldName() : "[" + ref.getIndex() + "]")
                .collect(Collectors.joining("."));

        return String.format(
                "El campo '%s' tiene un valor inválido. Valor recibido: '%s'. Tipo esperado: %s",
                fieldPath,
                cause.getValue(),
                cause.getTargetType().getSimpleName()
        );
    }
}