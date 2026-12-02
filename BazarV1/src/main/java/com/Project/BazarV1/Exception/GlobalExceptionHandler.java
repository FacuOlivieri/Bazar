package com.Project.BazarV1.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    public record ApiErrorBody(int status, String message) {
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiErrorBody> notFound(NotFoundException ex) {
        return build(HttpStatus.NOT_FOUND, ex);
    }

    @ExceptionHandler({
            NotEnoughStock.class,
            InvalidCouponException.class,
            InvalidUserException.class,
            InvalidRoleException.class,
            InvalidPermissionException.class})
    public ResponseEntity<ApiErrorBody> conflict(RuntimeException ex) {
        return build(HttpStatus.CONFLICT, ex);
    }

    @ExceptionHandler({InvalidClientException.class, InvalidProductException.class})
    public ResponseEntity<ApiErrorBody> badRequest(IllegalArgumentException ex) {
        return build(HttpStatus.BAD_REQUEST, ex);
    }

    private static ResponseEntity<ApiErrorBody> build(HttpStatus status, RuntimeException ex) {
        return ResponseEntity.status(status).body(new ApiErrorBody(status.value(), ex.getMessage()));
    }
}
