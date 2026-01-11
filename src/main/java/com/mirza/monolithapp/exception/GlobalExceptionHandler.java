package com.mirza.monolithapp.exception;

import com.mirza.monolithapp.dto.ApiError;
import com.mirza.monolithapp.exception.ResourceNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 1) Validation xətaları ( @Valid )
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidationException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {
        List<String> errors = ex.getBindingResult()
// 👉 Spring-in topladığı BÜTÜN validation xətalarının olduğu qutunu açır

                .getFieldErrors()
// 👉 Yalnız field-lərə aid səhvləri götürür (name, price və s.)

                .stream()
// 👉 Bu səhvlərə bir-bir baxmağa başlayır

                .map(this::formatFieldError)
// 👉 Hər səhvi adam dilinə çevirir (name: boş ola bilməz)

                .toList();
// 👉 Hamısını List<String> halına salır

        ApiError body = ApiError.builder()
// 👉 Boş bir ApiError obyekti yığmağa başlayır

                .timestamp(LocalDateTime.now())
// 👉 Xətanın baş verdiyi vaxtı yazır

                .status(HttpStatus.BAD_REQUEST.value())
// 👉 HTTP status kodunu yazır (400)

                .error("Validation Error")
// 👉 Xətanın qısa adını yazır (başlıq kimi)

                .message("Göndərilən məlumatlarda səhvlər var")
// 👉 İstifadəçi üçün ümumi, başa düşülən mesaj

                .path(request.getRequestURI())
// 👉 Xəta hansı URL-də baş veribsə onu yazır

                .errors(errors)
// 👉 Yuxarıda topladığın validation error siyahısını əlavə edir

                .build();
// 👉 ApiError obyektini tam hazır vəziyyətə gətirir

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    private String formatFieldError(FieldError fe) {
        return fe.getField() + ": " + fe.getDefaultMessage();
    }

    // 2) Resource tapılmadı (Product, User və s.)
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(
            ResourceNotFoundException ex,
            HttpServletRequest request
    ) {
        ApiError body = ApiError.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.NOT_FOUND.value())
                .error("Not Found")
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    // 3) Digər bütün gözlənilməyən xətalar (fallback)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneric(
            Exception ex,
            HttpServletRequest request
    ) {
        ApiError body = ApiError.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .error("Internal Server Error")
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }
}
